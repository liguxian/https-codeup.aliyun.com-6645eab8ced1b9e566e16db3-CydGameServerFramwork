package com.cyd.freeworld.logic.battle.action;

import com.cyd.freeworld.cmd.BattleCmdModule;
import com.cyd.freeworld.cmd.CmdModule;
import com.cyd.freeworld.pb.battle.c2s.Test;
import com.cyd.gameserver.action.skeleton.annotation.ActionController;
import com.cyd.gameserver.action.skeleton.annotation.ActionMethod;
import org.springframework.stereotype.Component;

@Component
@ActionController(CmdModule.battleCmd)
public class Aaa {

    @ActionMethod(BattleCmdModule.testCmd)
    public Test test(Test test) {
        return test.setMsg("服务器收到消息 ：" + test.getMsg());
    }
}
