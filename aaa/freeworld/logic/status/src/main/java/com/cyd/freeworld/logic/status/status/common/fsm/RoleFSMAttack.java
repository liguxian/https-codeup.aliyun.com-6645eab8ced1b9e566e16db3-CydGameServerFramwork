package com.cyd.freeworld.logic.status.status.common.fsm;

/**
 * 攻击状态
 */
public class RoleFSMAttack extends RoleFSMStateBase{

    public RoleFSMAttack(RoleFSM roleFSM) {
        super(roleFSM);
    }

    @Override
    public void onEnter() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().attack_OnEnter();
    }

    @Override
    public void onUpdate() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().attack_OnUpdate();
    }

    @Override
    public void onLeave() {
        getCurrRoleFSM().getCurrRoleClient().getRoleClientFSMHandler().attack_OnLeave();
    }
}
