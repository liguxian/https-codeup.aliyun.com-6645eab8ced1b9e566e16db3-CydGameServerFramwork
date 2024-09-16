package com.cyd.freeworld.logic.status.status.common.fsm;

/**
 * 待机状态
 */
public class RoleFSMIdle extends RoleFSMStateBase{

    public RoleFSMIdle(RoleFSM roleFSM) {
        super(roleFSM);
    }

    @Override
    public void onEnter() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().idle_OnEnter();
    }

    @Override
    public void onUpdate() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().idle_OnUpdate();
    }

    @Override
    public void onLeave() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().idle_OnLeave();
    }
}
