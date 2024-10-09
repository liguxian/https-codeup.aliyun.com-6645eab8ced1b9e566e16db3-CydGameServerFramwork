package com.cyd.freeworld.logic.status.status.common.fsm;

/**
 * 奔跑状态
 */
public class RoleFSMRun extends RoleFSMStateBase {

    public RoleFSMRun(RoleFSM roleFSM) {
        super(roleFSM);
    }

    @Override
    public void onEnter() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().run_OnEnter();
    }

    @Override
    public void onUpdate() throws Exception {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().run_OnUpdate();
    }

    @Override
    public void onLeave() throws Exception {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().run_OnLeave();
    }

    // 重置数据
    public void onReset() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().run_OnReset();
    }
}
