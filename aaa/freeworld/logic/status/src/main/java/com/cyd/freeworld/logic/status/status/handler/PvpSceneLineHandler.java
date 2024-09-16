package com.cyd.freeworld.logic.status.status.handler;

import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.common.RoleLeaveSceneLineTypeEnum;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSMStateEnum;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneLine;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneSpawnMonsterPoint;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.pb.status.s2c.ES2C_ReturnRoleEnterSceneLine;
import com.cyd.freeworld.pb.status.s2c.ES2C_ReturnRoleLeaveSceneLine;
import com.cyd.freeworld.pb.status.s2c.ES2C_SceneLineRole_DATA;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import org.apache.commons.lang.StringUtils;

/**
 * 场景线处理器
 */
public class PvpSceneLineHandler {

    //所属场景线
    private PvpSceneLine ownerSceneLine;

    //上次执行时间(毫秒)
    private long lastTime;

    public PvpSceneLineHandler(PvpSceneLine pvpSceneLine) {
        ownerSceneLine = pvpSceneLine;
        lastTime = System.currentTimeMillis();
    }

    /**
     * 同步状态
     */
    public void syncStatus() throws InterruptedException {
        //设置到上一帧时间
        ownerSceneLine.setDeltaTime((System.currentTimeMillis() - lastTime) / 1000f);
        lastTime = System.currentTimeMillis();

        //tick刷怪点
        for (PvpSceneSpawnMonsterPoint pvpSceneSpawnMonsterPoint : ownerSceneLine.getSpawnMonsterPointMap().values()) {
            pvpSceneSpawnMonsterPoint.onUpdate();
        }

        //tick服务器内区域
        for (PvpSceneAoiArea pvpSceneAoiArea : ownerSceneLine.getRealAoiAreaMap().values()) {
            pvpSceneAoiArea.onUpdate();
        }
        //tick服务器边界区域
        for (PvpSceneAoiArea pvpSceneAoiArea : ownerSceneLine.getVirtualAoiAreaMap().values()) {
            pvpSceneAoiArea.onUpdate();
        }

        //休眠20秒 1000/20 = 50帧 即每秒执行50次
        Thread.sleep(20); //下面所有的逻辑执行完毕后才进行下一次休眠，用于替代TimeManager中的ticks
    }

    // 告诉其他玩家 我来了
    public void roleEnterSceneLine(RoleClientBase roleClient, RoleClientBase otherRole, FlowContext flowContext) {
        ES2C_ReturnRoleEnterSceneLine proto = new ES2C_ReturnRoleEnterSceneLine();

        proto.getRoleList().add(getSceneLineRoleData(roleClient));

        flowContext.broadcast(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.enterScene), proto, otherRole.getRoleId());
    }

    // 告诉其他玩家 我走了
    public void roleLeaveSceneLine(RoleClientBase roleClient, RoleClientBase otherRole, FlowContext flowContext) {
        ES2C_ReturnRoleLeaveSceneLine proto = new ES2C_ReturnRoleLeaveSceneLine();

        proto.setRoleId(roleClient.getRoleId());
        proto.setLeaveSceneLineType(RoleLeaveSceneLineTypeEnum.NORMAL.getCode());

        flowContext.broadcast(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.enterScene), proto, otherRole.getRoleId());
    }

    // 封装场景线角色数据
    public ES2C_SceneLineRole_DATA getSceneLineRoleData(RoleClientBase roleClient) {
        var pos = new Vector3()
                .setX(roleClient.getCurrPos().getX())
                .setY(roleClient.getCurrPos().getY())
                .setZ(roleClient.getCurrPos().getZ());
        int status = 0;
        Vector3 targetPos = null;
        if (roleClient.getRoleFSM() != null) {
            status = roleClient.getRoleFSM().getCurrStateType().getCode();
            if (status == RoleFSMStateEnum.RUN.getCode()) {
                //如果这个角色正在跑 发送移动目标点
                targetPos = new Vector3()
                        .setX(roleClient.getTargetPos().getX())
                        .setY(roleClient.getTargetPos().getY())
                        .setZ(roleClient.getTargetPos().getZ());
            }
        }

        return new ES2C_SceneLineRole_DATA()
                .setRoleId(roleClient.getRoleId())
                .setBaseRoleId(roleClient.getBaseRoleId())
                .setRoleType(roleClient.getRoleType())
                .setSex(roleClient.getSex())
                .setNickName(StringUtils.isNotBlank(roleClient.getNickName()) ? roleClient.getNickName() : "")
                .setLevel(roleClient.getLevel())
                .setMaxHP(roleClient.getBattleData().getBattleInfo().getMaxHp())
                .setCurrHP(roleClient.getBattleData().getBattleInfo().getCurrHp())
                .setMaxMP(roleClient.getBattleData().getBattleInfo().getMaxMp())
                .setCurrMP(roleClient.getBattleData().getBattleInfo().getCurrMp())
                .setCurrFury(roleClient.getBattleData().getBattleInfo().getCurrFury())
                .setCurrPos(pos)
                .setRotationY(roleClient.getRotationY())
                .setStatus(status)
                .setTargetPos(targetPos)
                ;
    }
}
