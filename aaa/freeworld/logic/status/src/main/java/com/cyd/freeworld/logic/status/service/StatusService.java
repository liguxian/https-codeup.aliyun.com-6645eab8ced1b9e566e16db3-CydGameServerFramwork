package com.cyd.freeworld.logic.status.service;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.cmd.RoleCmdModule;
import com.cyd.freeworld.common.enums.MsgErrorInfo;
import com.cyd.freeworld.common.utils.BeanConvert;
import com.cyd.freeworld.logic.status.status.common.PlayerActionTypeEnum;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.freeworld.logic.status.status.common.RoleBattleData;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSMStateEnum;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneLine;
import com.cyd.freeworld.logic.status.status.util.BattleUtil;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.pb.role.c2s.C2ES_EnterScene;
import com.cyd.freeworld.pb.s2s.ES2ES_OffLine;
import com.cyd.freeworld.pb.status.c2s.C2ES_ClickMove;
import com.cyd.freeworld.pb.status.c2s.C2ES_JoyStickMove;
import com.cyd.freeworld.pb.status.c2s.C2ES_JoyStickStop;
import com.cyd.gameserver.action.skeleton.core.communication.BrokerClientContext;
import com.cyd.gameserver.action.skeleton.core.exception.MsgException;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import com.cyd.gameserver.common.kit.CmdKit;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Component
public class StatusService {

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
        //从区域中移除
        sceneAoiArea.removeRole(playerClient, flowContext);
        //从场景线移除
        sceneAoiArea.getCurrSceneLine().getRoleClients().removeIf(roleClientBase -> roleClientBase.getRoleId() == roleId);

        //如果玩家新进入的场景和aoi不在本服务器中，则从ServerManager的角色列表中移除，且玩家不在本服务器边界的情况时，要更新玩家信息到数据库
        //玩家进入服务器时要从数据库拉取玩家数据，离开服务器(包括进入边界区域)时要保存玩家数据到数据库
        PvpSceneAoiArea newSceneAoiArea = ServerManager.sceneManager.getSceneAoi(c2ES_enterScene.getSceneId(), c2ES_enterScene.getAoiId());
        if (Objects.isNull(newSceneAoiArea)) { //离开本服务器
            ServerManager.playerClientMap.remove(roleId);
            //玩家传送到其他服务器，保存角色信息
            if(!sceneAoiArea.isVirtual()) {
                playerClient.updateRoleEntity();
                RoleManager.saveRoleEntity(playerClient.getRoleEntity());
            }
        } else { //还在本服务器
            //从本服务器区域进入边界区域，保存玩家信息
            if (!sceneAoiArea.isVirtual() && newSceneAoiArea.isVirtual()) {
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
    public void enterScene(C2ES_EnterScene c2ES_enterScene, FlowContext flowContext) throws Exception {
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

        //拉取玩家数据
        if (Objects.isNull(playerClient.getRoleEntity())) {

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

    /**
     * 角色下线
     *
     * @param flowContext 上下文
     */
    public void offline(FlowContext flowContext) {
        //获取玩家
        PlayerClient playerClient = ServerManager.getRole(flowContext);
        if (playerClient.getCurrSceneId() != 0) {
            //角色所在场景
            PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(playerClient.getCurrSceneId());
            PvpSceneLine pvpSceneLine = pvpScene.getDefaultPvpSceneLine();
            //从区域中移除
            PvpSceneAoiArea pvpSceneAoiArea = pvpSceneLine.getAllAoiAreaMap().get(playerClient.getCurrAoiId());
            //从区域中移除
            pvpSceneAoiArea.removeRole(playerClient, flowContext);
            //从场景线移除
            pvpSceneAoiArea.getCurrSceneLine().getRoleClients().removeIf(roleClientBase -> roleClientBase.getRoleId() == playerClient.getRoleId());
            //保存角色信息
            playerClient.updateRoleEntity();
        }
        //从游戏服上移除
        ServerManager.playerClientMap.remove(playerClient.getRoleId());
        //通知中心服角色下线，保存角色信息
        RequestMessage request = flowContext.getRequest();
        HeadMetadata headMetadata = request.getHeadMetadata();
        BrokerClientContext brokerClientContext = flowContext.option(FlowAttr.brokerClientContext);
        try {
            headMetadata.setCmdMerge(CmdKit.merge(RoleCmdModule.cmd, RoleCmdModule.offline));
            request.setData(BeanConvert.convertObject(playerClient, ES2ES_OffLine.class));
            brokerClientContext.oneway(request);
        } catch (Exception e) {
            throw new MsgException(MsgErrorInfo.OFF_LINE_ERROR);
        }
    }

    /**
     * 角色点击移动
     *
     * @param c2ES_clickMove
     * @param flowContext
     */
    public void clickMove(C2ES_ClickMove c2ES_clickMove, FlowContext flowContext) throws Exception {
        System.out.println("角色点击地面");
        List<Vector3> points = c2ES_clickMove.getPoints();
        if (CollectionUtil.isEmpty(points)) return;
        //获取玩家
        PlayerClient playerClient = (PlayerClient) flowContext.option(FlowAttr.actionBizParam);
        BattleUtil.PlayerMove(playerClient, points, PlayerActionTypeEnum.CLICK_MOVE.getCode(), flowContext, () -> {
            System.out.println("角色到达点击坐标");
            return null;
        });
    }

    /**
     * 角色摇杆移动
     *
     * @param c2ES_JoyStickMove
     * @param flowContext
     */
    public void joyStickMove(C2ES_JoyStickMove c2ES_JoyStickMove, FlowContext flowContext) throws Exception {
        System.out.println("角色摇杆按下");
        //获取玩家
        PlayerClient playerClient = (PlayerClient) flowContext.option(FlowAttr.actionBizParam);
        //角色所在场景
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(playerClient.getCurrSceneId());
        //模拟出来的目标点
        Vector3 moveDir = c2ES_JoyStickMove.getMoveDir().normalize();
        Vector3 targetPos = Vector3.add(c2ES_JoyStickMove.getCurrPos(), Vector3.multiple(moveDir, 0.5f));
        Vector3 protoTargetPos = Vector3.add(c2ES_JoyStickMove.getCurrPos(), Vector3.multiple(moveDir, 10f));
        //目标点能否到达
        if (!pvpScene.canArrive(targetPos)) {
            //停止移动
            playerClient.getRoleFSM().changeState(RoleFSMStateEnum.IDLE);
            return;
        }

        //通知场景线玩家
        PvpSceneLine pvpSceneLine = pvpScene.getDefaultPvpSceneLine();
        PvpSceneAoiArea sceneAoiArea = pvpSceneLine.getSceneAoiByAoiId(playerClient.getCurrAoiId());
        sceneAoiArea.roleMove(playerClient, protoTargetPos, PlayerActionTypeEnum.JOYSTICK_MOVE.getCode(), flowContext);

        playerClient.setMoveType(PlayerActionTypeEnum.JOYSTICK_MOVE.getCode());
        playerClient.setTargetPos(protoTargetPos);
        playerClient.setCurrPos(c2ES_JoyStickMove.getCurrPos());
        playerClient.getRoleFSM().changeState(RoleFSMStateEnum.RUN);
    }

    /**
     * 角色摇杆抬起
     * @param c2ES_joyStickStop
     * @param flowContext
     */
    public void joyStickStop(C2ES_JoyStickStop c2ES_joyStickStop, FlowContext flowContext) throws Exception {
        System.out.println("角色摇杆抬起");
        //获取玩家
        PlayerClient playerClient = (PlayerClient) flowContext.option(FlowAttr.actionBizParam);
        //角色所在场景
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(playerClient.getCurrSceneId());

        //修改当前位置
        playerClient.getRoleFSM().changeState(RoleFSMStateEnum.IDLE);
        playerClient.setCurrPos(c2ES_joyStickStop.getCurrPos());
        playerClient.setRotationY(c2ES_joyStickStop.getRotationY());
//        System.out.println(Thread.currentThread().getName() + " " + System.currentTimeMillis() +  " statusService " + playerClient.getCurrPos().toString());

        //通知场景线玩家
        PvpSceneLine pvpSceneLine = pvpScene.getDefaultPvpSceneLine();
        PvpSceneAoiArea sceneAoiArea = pvpSceneLine.getSceneAoiByAoiId(playerClient.getCurrAoiId());
        sceneAoiArea.roleIdle(playerClient, true, flowContext);
    }
}
