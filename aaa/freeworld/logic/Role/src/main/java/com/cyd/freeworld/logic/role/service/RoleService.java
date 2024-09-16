package com.cyd.freeworld.logic.role.service;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.cache.helper.RedisHelper;
import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.common.enums.MsgErrorInfo;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.common.enums.UniqueIdTypeEnum;
import com.cyd.freeworld.common.utils.BeanConvert;
import com.cyd.freeworld.common.utils.UniqueIdUtil;
import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.entity.role.RoleBattleInfo;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.entity.role.SimpleRoleEntity;
import com.cyd.freeworld.manager.RoleManager;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.pb.role.c2s.*;
import com.cyd.freeworld.pb.role.s2c.*;
import com.cyd.freeworld.repository.role.RoleRepository;
import com.cyd.freeworld.table.consts.SysConfig;
import com.cyd.freeworld.table.create.DTJobLevel;
import com.cyd.freeworld.table.create.DTSys_Scene;
import com.cyd.freeworld.table.create.DTSys_SceneListExt;
import com.cyd.freeworld.table.extCus.DTJobLevelListExtCus;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.communication.BrokerClientContext;
import com.cyd.gameserver.action.skeleton.core.exception.MsgException;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import com.cyd.gameserver.bolt.core.kit.ServerIdSettingKit;
import com.cyd.gameserver.bolt.core.kit.UserIdSettingKit;
import com.cyd.gameserver.common.kit.CmdKit;
import com.cyd.gameserver.common.kit.HashKit;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Component
public class RoleService {

    @Resource
    RoleRepository roleRepository;

    /**
     * 查询玩家角色列表
     */
    public ES2C_RoleList getRoleList(C2ES_RoleList c2ES_roleList) {
        long userId = c2ES_roleList.getUserId();
        List<ES2C_RoleList_Item> items = new ArrayList<>();

        //先从redis中查找
        List<SimpleRoleEntity> simpleRoleEntities = RedisHelper.listGet("freeworld:user:searchRole:" + userId + "_searchRole", 0, -1, SimpleRoleEntity.class);
        if (CollectionUtil.isNotEmpty(simpleRoleEntities)) {
            for (SimpleRoleEntity simpleRoleEntity : simpleRoleEntities) {
                ES2C_RoleList_Item es2C_roleList_item = BeanConvert.convertObject(simpleRoleEntity, ES2C_RoleList_Item.class).setRoleId(simpleRoleEntity.getId());
                items.add(es2C_roleList_item);
            }
        } else {
            List<RoleEntity> roleEntities = roleRepository.findByUserIdAndIsDeleteOrderByUpdateTimeDesc(userId, NumericEnum.ZERO.getCode());
            for (RoleEntity roleEntity : roleEntities) {
                ES2C_RoleList_Item es2C_roleList_item = BeanConvert.convertObject(roleEntity, ES2C_RoleList_Item.class).setRoleId(roleEntity.getId());
                items.add(es2C_roleList_item);
                simpleRoleEntities.add(BeanConvert.convertObject(roleEntity, SimpleRoleEntity.class));
            }
            //添加到redis中
            RedisHelper.leftPushAll("freeworld:user:searchRole:" + userId + "_searchRole", new ArrayList<>(simpleRoleEntities));
        }

        return new ES2C_RoleList().setRoleList(items);
    }

    /**
     * 创建角色
     */
    public ES2C_CreateRole createRole(C2ES_CreateRole c2ES_CreateRole) {
        //昵称判重
        //先查询redis
        long count = RedisHelper.setSet("freeworld:user:createRole:nickname", c2ES_CreateRole.getNickName());
        if(count == 0) {
            throw new MsgException(MsgErrorInfo.NICKNAME_EXIST);
        }
        //再查mongodb
        List<RoleEntity> roleEntities = roleRepository.findByNickNameAndIsDelete(c2ES_CreateRole.getNickName(), NumericEnum.ZERO.getCode());
        if (CollectionUtil.isNotEmpty(roleEntities)) {
            throw new MsgException(MsgErrorInfo.NICKNAME_EXIST);
        }
        try {
            //查询职业信息
            DTJobLevel jobLevel = DTJobLevelListExtCus.getJobLevel(Math.toIntExact(c2ES_CreateRole.getJobId()), 1);
            //战斗属性
            RoleBattleInfo battleInfo = new RoleBattleInfo()
                    .setMaxHp(jobLevel.HP())
                    .setCurrHp(jobLevel.HP())
                    .setMaxMp(jobLevel.MP())
                    .setCurrMp(jobLevel.MP())
                    .setAtk(jobLevel.atk())
                    .setDef(jobLevel.def())
                    .setCriticalRate(jobLevel.criticalRate())
                    .setCriticalResRate(jobLevel.criticalResRate())
                    .setCriticalStrengthRate(jobLevel.criticalStrengthRate())
                    .setBlockRate(jobLevel.blockRate())
                    .setBlockResRate(jobLevel.blockResRate())
                    .setBlockStrengthRate(jobLevel.blockStrengthRate())
                    .setInjureRate(jobLevel.injureRate())
                    .setInjureResRate(jobLevel.injureResRate())
                    .setExSkillInjureRate(jobLevel.eXSkillInjureRate())
                    .setExSkillInjureResRate(jobLevel.eXSkillInjureResRate())
                    .setIgnoreDefRate(jobLevel.IgnoreDefRate());
            //初始场景
            String[] split = SysConfig.NewRole_InitSceneId.split("_");
            Integer currSceneId = Integer.valueOf(split[0]);
            //初始AoiId
            Integer currAoiId = Integer.valueOf(split[5]);
            //出生点
            Vector3 bornPosition = new Vector3()
                    .setX(Float.parseFloat(split[1]))
                    .setY(Float.parseFloat(split[2]))
                    .setZ(Float.parseFloat(split[3]));
            //Y轴旋转
            Float rotationY = Float.parseFloat(split[4]);

            RoleEntity roleEntity = BeanConvert.convertObject(c2ES_CreateRole, RoleEntity.class)
                    .setLevel(1)
                    .setBattleInfo(battleInfo)
                    .setCurrSceneId(currSceneId)
                    .setCurrAoiId(currAoiId)
                    .setCurrPos(bornPosition)
                    .setRotationY(rotationY);
            roleEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.ROLE.getCode()));
            roleEntity.create();
            roleRepository.insert(roleEntity);

            //加入redis
            RedisHelper.leftPushAll("freeworld:user:searchRole:" + c2ES_CreateRole.getUserId() + "_searchRole", Collections.singleton(BeanConvert.convertObject(roleEntity, SimpleRoleEntity.class)));

            return new ES2C_CreateRole().setRoleId(roleEntity.getId());
        } catch (Throwable e) {
            throw new MsgException(MsgErrorInfo.CREATE_ROLE_FAIL);
        }
    }

    /**
     * 进入游戏
     *
     * @param c2ES_enterGame
     * @param flowContext
     * @return
     */
    @Transactional
    public ES2C_EnterGameComplete enterGame(C2ES_EnterGame c2ES_enterGame, FlowContext flowContext) {
        //查询玩家信息
        RoleEntity roleEntity = RoleManager.getRoleEntity(c2ES_enterGame.getRoleId());

        //为userSession设置roleId
        Boolean success = UserIdSettingKit.settingUserId(flowContext, roleEntity.getId());
        MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(success);

        return BeanConvert.convertObject(roleEntity, ES2C_EnterGameComplete.class)
                .setRoleId(roleEntity.getId())
                .setCurrHP(roleEntity.getBattleInfo().getCurrHp())
                .setCurrMP(roleEntity.getBattleInfo().getCurrMp())
                .setMaxHP(roleEntity.getBattleInfo().getMaxHp())
                .setMaxMP(roleEntity.getBattleInfo().getMaxMp())
                .setCurrFury(roleEntity.getBattleInfo().getCurrFury())
                ;
    }

    /**
     * 申请进入场景
     *
     * @param c2ES_enterGameApply
     * @param flowContext
     * @return
     */
    @Transactional
    public ES2C_EnterSceneApply enterSceneApply(C2ES_EnterSceneApply c2ES_enterGameApply, FlowContext flowContext) {
        long userId = flowContext.getUserId();

        //拉区玩家数据
        RoleEntity roleEntity = RoleManager.getRoleEntity(userId);

        //根据场景和aoi获取玩家要进入的状态逻辑服
        int sceneId = c2ES_enterGameApply.getSceneId();
        int aoiId = c2ES_enterGameApply.getAoiId();
        Vector3 pos;
        float rotationY;
        if (aoiId == 0) {
            DTSys_Scene dtSys_scene = DTSys_SceneListExt.getEntity(sceneId);
            pos = new Vector3()
                    .setX(dtSys_scene.PlayerBornPos(1))
                    .setY(dtSys_scene.PlayerBornPos(2))
                    .setZ(dtSys_scene.PlayerBornPos(3));
            rotationY = dtSys_scene.RotationY();
            if (dtSys_scene.AoiId() != 0) {
                aoiId = dtSys_scene.AoiId();
            } else {
                //根据场景和坐标查询aoiId
                AoiAreaData sceneAoi = ServerConfig.getSceneAoi(sceneId, pos);
                if (Objects.nonNull(sceneAoi)) {
                    aoiId = sceneAoi.getAreaId();
                }
            }
        } else {
            pos = roleEntity.getCurrPos();
            rotationY = roleEntity.getRotationY();
        }

        return new ES2C_EnterSceneApply()
                .setSceneId(sceneId)
                .setAoiId(aoiId)
                .setCurrPos(pos)
                .setRotationY(rotationY);
    }

    /**
     * 进入场景
     *
     * @param c2ES_enterScene
     * @param flowContext
     * @return
     */
    @Transactional
    public void enterScene(C2ES_EnterScene c2ES_enterScene, FlowContext flowContext) {
        RequestMessage request = flowContext.getRequest();
        HeadMetadata headMetadata = request.getHeadMetadata();

        //根据场景和aoi获取玩家要进入的状态逻辑服
        List<Integer> serverIds = ServerConfig.getServerId(c2ES_enterScene.getSceneId(), c2ES_enterScene.getAoiId());
        if (CollectionUtil.isEmpty(serverIds)) return;
        serverIds = serverIds.stream().map(serverId -> HashKit.hash32(String.valueOf(serverId))).collect(Collectors.toList());

        //玩家当前所在的状态逻辑服
        List<Integer> endPointClientIds = headMetadata.getEndPointClientIds();
        //为userSession设置服务器信息
        boolean success = ServerIdSettingKit.settingServerId(flowContext, serverIds);
        MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(success);

        BrokerClientContext brokerClientContext = flowContext.option(FlowAttr.brokerClientContext);

        //通知玩家当前所在的状态逻辑服 玩家离开当前场景
        if (CollectionUtil.isNotEmpty(endPointClientIds)) {
            try {
                RequestMessage requestMessage = request.createRequestMessage(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.leaveScene), c2ES_enterScene);
                requestMessage.getHeadMetadata().setEndPointClientIds(endPointClientIds);
                brokerClientContext.oneway(requestMessage);
            } catch (Exception e) {
                throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
            }
        }

        //通知要进入的状态逻辑服 玩家进入场景
        try {
            headMetadata.setCmdMerge(CmdKit.merge(StatusCmdModule.cmd, StatusCmdModule.enterScene));
            brokerClientContext.oneway(request);
        } catch (Exception e) {
            throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
        }
    }
}






















































































