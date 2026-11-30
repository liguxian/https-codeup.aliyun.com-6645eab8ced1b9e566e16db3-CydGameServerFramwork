package com.cyd.freeworld.logic.role.service;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.cache.helper.RedisHelper;
import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.common.enums.MsgErrorInfo;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.common.enums.UniqueIdTypeEnum;
import com.cyd.freeworld.common.utils.CommonUtils;
import com.cyd.freeworld.common.utils.UniqueIdUtil;
import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.entity.role.RoleBattleInfo;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.entity.role.SimpleRoleEntity;
import com.cyd.freeworld.logic.role.kit.UserIdSettingKit;
import com.cyd.freeworld.logic.role.manager.RoleManager;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.pb.role.c2s.*;
import com.cyd.freeworld.pb.role.s2c.*;
import com.cyd.freeworld.pb.s2s.ES2ES_OffLine;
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
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.kit.ServerIdSettingKit;
import com.cyd.gameserver.common.kit.ArrayKit;
import com.cyd.gameserver.common.kit.CmdKit;
import com.cyd.gameserver.common.kit.CollKit;
import com.cyd.gameserver.common.kit.HashKit;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Slf4j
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
                ES2C_RoleList_Item es2C_roleList_item = CommonUtils.copy(simpleRoleEntity, ES2C_RoleList_Item.class).setRoleId(simpleRoleEntity.getId());
                items.add(es2C_roleList_item);
            }
        } else {
            List<RoleEntity> roleEntities = roleRepository.findByUserIdAndIsDeleteOrderByUpdateTimeDesc(userId, NumericEnum.ZERO.getCode());
            for (RoleEntity roleEntity : roleEntities) {
                ES2C_RoleList_Item es2C_roleList_item = CommonUtils.copy(roleEntity, ES2C_RoleList_Item.class).setRoleId(roleEntity.getId());
                items.add(es2C_roleList_item);
                simpleRoleEntities.add(CommonUtils.copy(roleEntity, SimpleRoleEntity.class));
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
        if (count == 0) {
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
            assert jobLevel != null;
            RoleBattleInfo battleInfo = RoleBattleInfo.build(jobLevel);
            //初始场景
            String[] split = SysConfig.NewRole_InitSceneId.split("_");
            int currSceneId = Integer.parseInt(split[0]);
            //初始AoiId
            int currAoiId = Integer.parseInt(split[5]);
            //出生点
            Vector3 bornPosition = new Vector3()
                    .setX(Float.parseFloat(split[1]))
                    .setY(Float.parseFloat(split[2]))
                    .setZ(Float.parseFloat(split[3]));
            //Y轴旋转
            float rotationY = Float.parseFloat(split[4]);

            RoleEntity roleEntity = CommonUtils.copy(c2ES_CreateRole, RoleEntity.class)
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
            RedisHelper.leftPushAll("freeworld:user:searchRole:" + c2ES_CreateRole.getUserId() + "_searchRole", Collections.singleton(CommonUtils.copy(roleEntity, SimpleRoleEntity.class)));

            return new ES2C_CreateRole().setRoleId(roleEntity.getId());
        } catch (Throwable e) {
            log.error("创建角色失败: ", e);
            RedisHelper.setDel("freeworld:user:createRole:nickname", c2ES_CreateRole.getNickName());
            throw new MsgException(MsgErrorInfo.CREATE_ROLE_FAIL);
        }
    }

    /**
     * 进入游戏
     *
     * @param c2ES_enterGame 请求参数
     * @param flowContext    上下文
     * @return ES2C_EnterGameComplete
     */
    @Transactional
    public ES2C_EnterGameComplete enterGame(C2ES_EnterGame c2ES_enterGame, FlowContext flowContext) {
        //查询玩家信息
        RoleEntity roleEntity = RoleManager.getRoleEntity(c2ES_enterGame.getRoleId());
        MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(Objects.nonNull(roleEntity));

        //为对外服userSession设置roleId
        boolean success = UserIdSettingKit.settingUserId(flowContext, roleEntity.getId());
        MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(success);

        //todo 设置玩家中心服id到对外服
        //todo 保存玩家信息到中心服

        return CommonUtils.copy(roleEntity, ES2C_EnterGameComplete.class)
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
     * @param c2ES_enterGameApply 请求参数
     * @param flowContext         上下文
     * @return ES2C_EnterSceneApply
     */
    @Transactional
    public ES2C_EnterSceneApply enterSceneApply(C2ES_EnterSceneApply c2ES_enterGameApply, FlowContext flowContext) {
        long userId = flowContext.getUserId();

        //拉取玩家数据
        RoleEntity roleEntity = RoleManager.getRoleEntity(userId);
        //检查玩家状态
        checkRoleStatus(roleEntity);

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
     * @param c2ES_enterScene 请求参数
     * @param flowContext     上下文
     */
    @Transactional
    public void enterScene(C2ES_EnterScene c2ES_enterScene, FlowContext flowContext) {
        //根据场景和aoi获取玩家要进入的状态逻辑服，不存在报错
        List<String> serverList = ServerConfig.getServerId(c2ES_enterScene.getSceneId(), c2ES_enterScene.getAoiId());
        MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(!CollKit.isEmpty(serverList));

        RequestMessage request = flowContext.getRequest();
        HeadMetadata headMetadata = request.getHeadMetadata();
        BrokerClient brokerClient = (BrokerClient) flowContext.option(FlowAttr.brokerClientContext);
        //玩家当前所在的状态逻辑服
        int[] endPointClientIds = headMetadata.getEndPointClientIds();
        //通知玩家当前所在的状态逻辑服 玩家离开当前场景
        if (!ArrayKit.isEmpty(endPointClientIds)) {
            try {
                RequestMessage requestMessage = request.createRequestMessage(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.leaveScene), c2ES_enterScene);
                requestMessage.getHeadMetadata().setEndPointClientIds(endPointClientIds);
                brokerClient.invokeSync(requestMessage);
            } catch (Exception e) {
                throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
            }
        }
        //通知要进入的状态逻辑服 玩家进入场景
        int[] serverIds = serverList.stream().mapToInt(HashKit::hash32).toArray();
        try {
            headMetadata.setCmdMerge(CmdKit.merge(StatusCmdModule.cmd, StatusCmdModule.enterScene));
            headMetadata.setEndPointClientIds(serverIds);
            brokerClient.oneway(request);
        } catch (Exception e) {
            throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
        }
        //todo 计算endPointClients不在serverIds中的，移除逻辑服
        //todo 计算endPointClients不在serverIds中的，移除逻辑服
        //检查玩家要进入的状态逻辑服是否在当前状态逻辑服列表中,若有不存在的，则更新userSession服务器信息
        if (ArrayKit.isEmpty(endPointClientIds) || serverList.stream().anyMatch(serverId -> !Arrays.asList(endPointClientIds).contains(serverId))) {
            //为userSession设置服务器信息
            boolean success = ServerIdSettingKit.settingServerId(flowContext, serverList);
            MsgErrorInfo.ENTER_GAME_ERROR.assertTrue(success);
        }
    }

    /**
     * 下线
     *
     * @param es2ES_offLine 请求参数
     */
    @Transactional
    public void offline(ES2ES_OffLine es2ES_offLine) {
        RoleManager.updteRoleEntity(es2ES_offLine);
        RoleManager.roleEntityMap.remove(es2ES_offLine.getRoleId());
    }

    /**
     * 检查玩家状态
     * @param roleEntity 玩家数据
     */
    private void checkRoleStatus(RoleEntity roleEntity) {
    }
}






















































































