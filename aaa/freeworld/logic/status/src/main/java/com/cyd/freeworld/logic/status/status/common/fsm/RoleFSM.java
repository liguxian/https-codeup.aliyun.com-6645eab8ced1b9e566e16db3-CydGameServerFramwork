package com.cyd.freeworld.logic.status.status.common.fsm;

import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 角色状态机管理器
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleFSM {

    //当前角色
    public RoleClientBase currRoleClient;

    //当前状态
    private RoleFSMStateBase currState;

    //当前角色状态枚举
    public RoleFSMStateEnum currStateType;

    //状态字典
    private Map<RoleFSMStateEnum, RoleFSMStateBase> stateMap = new ConcurrentHashMap<>();

    public RoleFSMRun roleFSMRun;

    public RoleFSM(RoleClientBase roleClientBase) {
        currRoleClient = roleClientBase;

        roleFSMRun = new RoleFSMRun(this);
        stateMap.put(RoleFSMStateEnum.IDLE, new RoleFSMIdle(this));
        stateMap.put(RoleFSMStateEnum.RUN, roleFSMRun);
        stateMap.put(RoleFSMStateEnum.ATTACK, new RoleFSMAttack(this));
        stateMap.put(RoleFSMStateEnum.HURT, new RoleFSMHurt(this));
        stateMap.put(RoleFSMStateEnum.DIE, new RoleFSMDie(this));
    }

    public void onUpdate() throws Exception {
        if (currState == null) return;

        currState.onUpdate();
    }

    //切换状态
    public void changeState(RoleFSMStateEnum newState) throws Exception {
        //两个状态一样，不重复进入
        if (currStateType == newState) return;

        if (currState != null) currState.onLeave();

        currStateType = newState;
        currState = stateMap.get(currStateType);

        //进入新状态
        currState.onEnter();
    }
}
