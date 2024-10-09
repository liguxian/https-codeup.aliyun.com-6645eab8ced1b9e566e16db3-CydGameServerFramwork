package com.cyd.freeworld.logic.status.status.common.fsm;

import com.cyd.freeworld.logic.status.status.common.RoleClientBase;

/**
 * 角色状态机处理器
 */
public interface IRoleClientFSMHandler {

    //初始化
    void init(RoleClientBase roleClientBase);

    void onUpdate();

    void idle_OnEnter();

    void run_OnReset();

    void idle_OnUpdate();

    void idle_OnLeave();

    void run_OnEnter();

    void run_OnUpdate() throws Exception;

    void run_OnLeave() throws Exception;

    void attack_OnEnter();

    void attack_OnUpdate();

    void attack_OnLeave();

    void hurt_OnEnter();

    void hurt_OnUpdate();

    void hurt_OnLeave();

    void die_OnEnter();

    void die_OnUpdate();

    void die_OnLeave();
}
