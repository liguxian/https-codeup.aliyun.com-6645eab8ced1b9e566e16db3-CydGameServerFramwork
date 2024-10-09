package com.cyd.freeworld.logic.status.status.common.fsm;

import com.cyd.freeworld.logic.status.status.common.PlayerActionTypeEnum;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.logic.status.status.util.BattleUtil;
import com.cyd.freeworld.pb.common.Vector3;

import java.text.DecimalFormat;
import java.util.Objects;

public class PlayerClientFSMHandler implements IRoleClientFSMHandler {

    private PlayerClient playerClient;

    /**
     * 到上一帧时间(毫秒)
     */
    private float deltaTime = 0;

    @Override
    public void init(RoleClientBase roleClientBase) {
        playerClient = (PlayerClient) roleClientBase;
    }

    @Override
    public void onUpdate() {

    }

    @Override
    public void idle_OnEnter() {

    }

    @Override
    public void run_OnReset() {
        if (playerClient.getMoveType() == PlayerActionTypeEnum.JOYSTICK_MOVE.getCode()) return;

//        System.out.println("Run_OnReset");
        playerClient.setRunTime(0);
        playerClient.setCurrWayPointIndex(1);
        playerClient.setTurnComplete(false);
    }

    @Override
    public void idle_OnUpdate() {

    }

    @Override
    public void idle_OnLeave() {

    }

    @Override
    public void run_OnEnter() {
        //场景
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(playerClient.getCurrSceneId());
        if (Objects.isNull(pvpScene)) return;
        deltaTime = pvpScene.getDefaultPvpSceneLine().getDeltaTime();
        if (playerClient.getMoveType() == PlayerActionTypeEnum.JOYSTICK_MOVE.getCode()) return;
        playerClient.setRunTime(0);
        playerClient.setCurrWayPointIndex(1);
        playerClient.setCurrPos(playerClient.getPathPoints().get(0));
        playerClient.setTurnComplete(false);
        //计算移动的距离
        float pathLen = BattleUtil.getPathLen(playerClient.getPathPoints());
        playerClient.setMoveDis(pathLen);
        //所需时间（秒）
        float needTime = pathLen / playerClient.getRunSpeed();
        needTime -= playerClient.getPing() * 0.001f;
        playerClient.setRunNeedTime(needTime);
        //修正速度
        float modifySpeed = pathLen / needTime;
//        System.out.println(String.format("RoleId = %s ModifyRunSpeed = %s dis = %s RunNeedTime = %s", playerClient.getRoleId(), modifySpeed, pathLen, needTime));
        //限制修正速度在10到15，因为如果延迟非常高的话，到达所需时间可能为负的
        playerClient.setModifyRunSpeed(Math.max(10, Math.min(modifySpeed, 15)));
    }

    @Override
    public void run_OnUpdate() throws Exception {
        if (playerClient.getMoveType() == PlayerActionTypeEnum.JOYSTICK_MOVE.getCode()) {
            JoystickMove();
        } else {
            ClickMove();
        }
    }

    private void JoystickMove() {
        playerClient.setRunBeginPos(playerClient.getCurrPos());
        playerClient.setRunEndPos(playerClient.getTargetPos());
        //移动方向
        Vector3 dir = Vector3.vector3(playerClient.getRunBeginPos(), playerClient.getRunEndPos()).normalize();
        playerClient.setRunDir(dir);
        //距离/速度=时间（秒）
        float dis = Vector3.distance(playerClient.getRunBeginPos(), playerClient.getRunEndPos());
        float needTime = dis / playerClient.getRunSpeed();
        needTime -= playerClient.getPing() * 0.001f;
        playerClient.setRunNeedTime(needTime);
        //修正速度
        float modifySpeed = dis / needTime;
        //限制修正速度在10到15，因为如果延迟非常高的话，到达所需时间可能为负的
        if (needTime <= 0) {
            modifySpeed = 10;
        }
        //modifySpeed = Math.max(10, Math.min(modifySpeed, 15));
        playerClient.setModifyRunSpeed(modifySpeed);
//        System.out.println(String.format("RoleId = %s ModifyRunSpeed = %s dis = %s RunNeedTime = %s", playerClient.getRoleId(), modifySpeed, dis, needTime));

        //一帧移动的距离
        playerClient.setRunDir(dir.multiple(deltaTime * 0.001f).multiple(modifySpeed));
//        System.out.println("JoystickMove m_Deltatime " + deltaTime);
//        System.out.println("JoystickMove ModifyRunSpeed " + modifySpeed);
//        System.out.println("JoystickMove RunDir 02 " + playerClient.getRunDir());

        //修改当前位置
//        System.out.println(Thread.currentThread().getName() + " " + System.currentTimeMillis() + " " + "currPos " + playerClient.getCurrPos().toString());
        playerClient.setCurrPos(playerClient.getCurrPos().add(playerClient.getRunDir()));
//        System.out.println(Thread.currentThread().getName() + " " + System.currentTimeMillis() + " " + playerClient.getCurrPos().toString());

        //如果角色移动过头了 方向会不相等 那么不重新计算y轴
        if (Vector3.vector3(playerClient.getRunEndPos(), playerClient.getCurrPos()).normalize().equals(dir)) {
            //转身
            float y = (float) Math.atan2((playerClient.getRunEndPos().getX() - playerClient.getCurrPos().getX()),
                    (playerClient.getRunEndPos().getZ() - playerClient.getCurrPos().getZ())) * 180 / (float) Math.PI;

            playerClient.setRotationY(y);

//            System.out.println("JoystickMove y " + y);
        }
    }

    private void ClickMove() throws Exception {
        playerClient.setRunTime(playerClient.getRunTime() + deltaTime);
        if (playerClient.getCurrWayPointIndex() == playerClient.getPathPoints().size()) {
//            System.out.println(String.format("Run_OnUpdate ChangeState To Idle Role = %s", playerClient.getRoleId()));
            playerClient.getRoleFSM().changeState(RoleFSMStateEnum.IDLE);
            return;
        }

        if (!playerClient.isTurnComplete()) {
            playerClient.setRunEndPos(playerClient.getPathPoints().get(playerClient.getCurrWayPointIndex()));
            playerClient.setRunBeginPos(playerClient.getPathPoints().get(playerClient.getCurrWayPointIndex() - 1));
            playerClient.setRunDir(Vector3.vector3(playerClient.getRunEndPos(), playerClient.getRunBeginPos()).normalize());

            float y = (float) Math.atan2((playerClient.getRunEndPos().getX() - playerClient.getRunBeginPos().getX()),
                    (playerClient.getRunEndPos().getZ() - playerClient.getRunBeginPos().getZ())) * 180 / (float) Math.PI;
            playerClient.setRotationY(y);
            playerClient.setTurnComplete(true);

//            System.out.println(String.format("Run_OnUpdate Role = %s Turn RunBeginPos = %s RunEndPos = %s", playerClient.getRoleId(), playerClient.getRunBeginPos(), playerClient.getRunEndPos()));
        }

        //时间*速度=距离
        float dis = playerClient.getRunTime() * 0.001f * playerClient.getModifyRunSpeed();
        playerClient.setCurrPos(Vector3.add(playerClient.getRunBeginPos(), Vector3.multiple(playerClient.getRunDir(), dis)));
        // m_PlayerForGameClient.CurrRotationY = Vector3.Angle(new Vector3(0, 0, 1), m_PlayerForGameClient.RunDir); //另一种计算旋转的方法

        float distance = Vector3.distance(playerClient.getRunBeginPos(), playerClient.getRunEndPos());
        if (dis >= distance) {
            playerClient.setCurrPos(playerClient.getRunEndPos()); //位置修正
            playerClient.setRunTime(0);
            playerClient.setTurnComplete(false);
            playerClient.setCurrWayPointIndex(playerClient.getCurrWayPointIndex() + 1);
        }
    }

    @Override
    public void run_OnLeave() throws Exception {
        playerClient.setRunDir(null);
        playerClient.setRunTime(0);
        playerClient.setRunNeedTime(0);
        playerClient.setRunBeginPos(null);
        playerClient.setRunEndPos(null);
        playerClient.setMoveDis(0);
        playerClient.setModifyRunSpeed(10);
        playerClient.setTurnComplete(false);
        playerClient.setCurrWayPointIndex(0);
        playerClient.setTargetPos(null);
        playerClient.setMoveType(0);
        //如果是摇杆移动，不触发移动完毕回调
        if (playerClient.getMoveType() != PlayerActionTypeEnum.JOYSTICK_MOVE.getCode() && Objects.nonNull(playerClient.getOnMoveComplete())) {
            playerClient.getOnMoveComplete().call();
        }
    }

    @Override
    public void attack_OnEnter() {

    }

    @Override
    public void attack_OnUpdate() {

    }

    @Override
    public void attack_OnLeave() {

    }

    @Override
    public void hurt_OnEnter() {

    }

    @Override
    public void hurt_OnUpdate() {

    }

    @Override
    public void hurt_OnLeave() {

    }

    @Override
    public void die_OnEnter() {

    }

    @Override
    public void die_OnUpdate() {

    }

    @Override
    public void die_OnLeave() {

    }
}
