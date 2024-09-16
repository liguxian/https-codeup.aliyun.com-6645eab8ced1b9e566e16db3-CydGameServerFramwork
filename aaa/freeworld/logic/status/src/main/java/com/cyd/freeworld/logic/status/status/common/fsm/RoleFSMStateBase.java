package com.cyd.freeworld.logic.status.status.common.fsm;


import lombok.Data;

/**
 * 角色状态基类
 */
@Data
public abstract class RoleFSMStateBase {

    private RoleFSM currRoleFSM;

    public RoleFSMStateBase(RoleFSM roleFSM) {
        this.currRoleFSM = roleFSM;
    }

    public abstract void onEnter();
    public abstract void onUpdate();
    public abstract void onLeave();
}
