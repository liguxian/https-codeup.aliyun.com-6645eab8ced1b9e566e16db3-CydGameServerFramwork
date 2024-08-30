package com.cyd.gameserver.test.logic.battle.action;

import com.cyd.gameserver.action.skeleton.annotation.ActionController;
import com.cyd.gameserver.action.skeleton.annotation.ActionMethod;
import com.cyd.gameserver.test.logic.battle.pb.TestMsg;
import org.springframework.stereotype.Component;

@Component
@ActionController(1)
public class BattleAction {

    @ActionMethod(1)
    public TestMsg test1(TestMsg msg){
        return msg.setMsg("response - " + msg.getMsg());
    }
}
