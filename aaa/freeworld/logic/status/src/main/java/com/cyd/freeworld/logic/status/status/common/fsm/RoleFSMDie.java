package com.cyd.freeworld.logic.status.status.common.fsm;

/**
 * 死亡状态
 */
public class RoleFSMDie extends RoleFSMStateBase{

    public RoleFSMDie(RoleFSM roleFSM) {
        super(roleFSM);
    }

    @Override
    public void onEnter() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().die_OnEnter();
    }

    @Override
    public void onUpdate() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().die_OnUpdate();
    }

    @Override
    public void onLeave() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().die_OnLeave();
    }
}
