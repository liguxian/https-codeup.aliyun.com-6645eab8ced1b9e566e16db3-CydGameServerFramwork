package com.cyd.freeworld.logic.status.status.common.fsm;

import com.cyd.freeworld.logic.status.status.common.MonsterClient;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.freeworld.logic.status.status.common.RoleClientBase;

public class MonsterClientFSMHandler implements IRoleClientFSMHandler{

    private MonsterClient monsterClient;

    @Override
    public void init(RoleClientBase roleClientBase) {
        monsterClient = (MonsterClient) roleClientBase;
    }

    @Override
    public void onUpdate() {

    }

    @Override
    public void idle_OnEnter() {

    }

    @Override
    public void run_OnReset() {

    }

    @Override
    public void idle_OnUpdate() {

    }

    @Override
    public void idle_OnLeave() {

    }

    @Override
    public void run_OnEnter() {

    }

    @Override
    public void run_OnUpdate() {

    }

    @Override
    public void run_OnLeave() {

    }

    @Override
    public void attack_OnEnter() {

    }

    @Override
    public void attack_OnUpdate() {

    }

    @Override
    public void attack_OnLeave() {

    }

    @Override
    public void hurt_OnEnter() {

    }

    @Override
    public void hurt_OnUpdate() {

    }

    @Override
    public void hurt_OnLeave() {

    }

    @Override
    public void die_OnEnter() {

    }

    @Override
    public void die_OnUpdate() {

    }

    @Override
    public void die_OnLeave() {

    }
}
