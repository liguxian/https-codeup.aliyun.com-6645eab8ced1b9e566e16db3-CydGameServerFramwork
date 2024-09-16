package com.cyd.freeworld.logic.status.status.common.fsm;

/**
 * 受伤状态
 */
public class RoleFSMHurt extends RoleFSMStateBase{

    public RoleFSMHurt(RoleFSM roleFSM) {
        super(roleFSM);
    }

    @Override
    public void onEnter() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().hurt_OnEnter();
    }

    @Override
    public void onUpdate() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().hurt_OnUpdate();
    }

    @Override
    public void onLeave() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().hurt_OnLeave();
    }
}
