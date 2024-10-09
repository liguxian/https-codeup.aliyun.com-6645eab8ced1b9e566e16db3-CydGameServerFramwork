package com.cyd.freeworld.logic.status.status.common.fsm;


import lombok.Getter;
import lombok.Setter;

/**
 * 角色状态基类
 */
@Getter
@Setter
public abstract class RoleFSMStateBase {

    private RoleFSM currRoleFSM;

    public RoleFSMStateBase(RoleFSM roleFSM) {
        this.currRoleFSM = roleFSM;
    }

    public abstract void onEnter();
    public abstract void onUpdate() throws Exception;
    public abstract void onLeave() throws Exception;
}
