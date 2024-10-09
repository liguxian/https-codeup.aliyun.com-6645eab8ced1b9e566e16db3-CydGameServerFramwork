package com.cyd.freeworld.logic.status.status.util;

import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSMStateEnum;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneLine;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.concurrent.Callable;

@UtilityClass
public class BattleUtil {

    public void PlayerMove(RoleClientBase role, List<Vector3> points, Integer playerActionType, FlowContext flowContext, Callable onMoveComplete) throws Exception {
        //目标点
        Vector3 targetPoint = points.get(points.size() - 1);
        //角色所在场景
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(role.getCurrSceneId());
        //目标点能否到达
        if (!pvpScene.canArrive(targetPoint)) {
            //修正前端位置 强拉回去
            return;
        }
        role.setOnMoveComplete(onMoveComplete);
        role.setTargetPos(targetPoint);
        role.setMoveType(playerActionType);
        role.setPathPoints(points);
        //设置角色状态为奔跑
        role.getRoleFSM().getRoleFSMRun().onReset();
        role.getRoleFSM().changeState(RoleFSMStateEnum.RUN);

        //通知场景线玩家
        PvpSceneLine pvpSceneLine = pvpScene.getDefaultPvpSceneLine();
        PvpSceneAoiArea sceneAoiArea = pvpSceneLine.getSceneAoiByAoiId(role.getCurrAoiId());
        sceneAoiArea.roleMove(role, targetPoint, playerActionType, flowContext);
    }

    /**
     * 计算点距离
     *
     * @param points
     * @return
     */
    public float getPathLen(List<Vector3> points) {
        float length = 0;
        int size = points.size();
        for (int i = 0; i < size - 1; i++) {
            length += Vector3.distance(points.get(i), points.get(i + 1));
        }
        return length;
    }
}
