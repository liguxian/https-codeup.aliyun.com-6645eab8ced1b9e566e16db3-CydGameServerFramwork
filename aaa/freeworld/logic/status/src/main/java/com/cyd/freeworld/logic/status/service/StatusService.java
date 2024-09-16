package com.cyd.freeworld.logic.status.service;

import com.cyd.freeworld.common.enums.MsgErrorInfo;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.freeworld.logic.status.status.common.RoleBattleData;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSMStateEnum;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneLine;
import com.cyd.freeworld.manager.RoleManager;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.pb.role.c2s.C2ES_EnterScene;
import com.cyd.freeworld.repository.role.RoleRepository;
import com.cyd.gameserver.action.skeleton.core.exception.MsgException;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Component
public class StatusService {

    @Resource
    RoleRepository roleRepository;

    private void loadRoleBattleData(PlayerClient playerClient) {
        if (Objects.nonNull(playerClient.getBattleData())) return;

        RoleBattleData battleData = new RoleBattleData()
                .setBattleInfo(playerClient.getRoleEntity().getBattleInfo());
        playerClient.setBattleData(battleData);
    }

    /**
     * 离开场景
     *
     * @param flowContext
     * @return
     */
    @Transactional
    public void leaveScene(C2ES_EnterScene c2ES_enterScene, FlowContext flowContext) {

        //找到玩家当前所在场景,把玩家从场景线和区域的角色列表中移除
        RequestMessage request = flowContext.getRequest();
        HeadMetadata headMetadata = request.getHeadMetadata();
        long roleId = headMetadata.getUserId();
        PlayerClient playerClient = ServerManager.playerClientMap.get(roleId);
        PvpSceneAoiArea sceneAoiArea = ServerManager.sceneManager.getSceneAoiByRole(roleId);
        if (Objects.isNull(sceneAoiArea)) {
            return;
        }
        sceneAoiArea.getRoleClientList().removeIf(roleClientBase -> roleClientBase.getRoleId() == roleId);
        sceneAoiArea.getCurrSceneLine().getRoleClients().removeIf(roleClientBase -> roleClientBase.getRoleId() == roleId);
        sceneAoiArea.removeRole(playerClient, flowContext);


        //如果玩家新进入的场景和aoi不在本服务器中，则从ServerManager的角色列表中移除，且玩家不在本服务器边界的情况时，要更新玩家信息到数据库
        //玩家进入服务器时要从数据库拉取玩家数据，离开服务器(包括进入边界区域)时要保存玩家数据到数据库
        PvpSceneAoiArea newSceneAoiArea = ServerManager.sceneManager.getSceneAoi(c2ES_enterScene.getSceneId(), c2ES_enterScene.getAoiId());
        if (Objects.isNull(newSceneAoiArea)) {
            ServerManager.playerClientMap.remove(roleId);
        } else {
            if (!newSceneAoiArea.isVirtual()) {
                playerClient.updateRoleEntity();
                RoleManager.saveRoleEntity(playerClient.getRoleEntity());
            }
        }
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
        int sceneId = c2ES_enterScene.getSceneId();
        int aoiId = c2ES_enterScene.getAoiId();
        Vector3 pos = c2ES_enterScene.getPos();
        float rotationY = c2ES_enterScene.getRotationY();

        //找到场景
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(sceneId);
        if (Objects.isNull(pvpScene)) {
            throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
        }

        //获取玩家
        PlayerClient playerClient = (PlayerClient) flowContext.option(FlowAttr.actionBizParam);

        //拉区玩家数据
        if (Objects.isNull(playerClient.getRoleEntity())) {
            RoleEntity roleEntity = roleRepository.findByIdAndIsDelete(playerClient.getRoleId(), NumericEnum.ZERO.getCode());
            playerClient.setRoleEntity(roleEntity)
                    .setJobId(roleEntity.getJobId())
                    .setNickName(roleEntity.getNickName());
            //加载玩家战斗数据
            loadRoleBattleData(playerClient);
        }

        //更新玩家在服务器的信息  在哪更新进roleEntity中？
        playerClient.setCurrSceneId(sceneId);
        playerClient.setCurrAoiId(aoiId);
        playerClient.setCurrPos(pos);
        playerClient.setRotationY(rotationY);
        //更改角色状态为待机
        playerClient.getRoleFSM().changeState(RoleFSMStateEnum.IDLE);

        //把玩家加入场景线 暂时只有一个场景线
        PvpSceneLine pvpSceneLine = pvpScene.getDefaultPvpSceneLine();

        //把玩家加入区域
        PvpSceneAoiArea pvpSceneAoiArea = pvpSceneLine.getAllAoiAreaMap().get(aoiId);
        pvpSceneAoiArea.addRole(playerClient, flowContext);
    }
}
