package com.cyd.freeworld.logic.status.action;

import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.logic.status.service.StatusService;
import com.cyd.freeworld.pb.role.c2s.C2ES_EnterScene;
import com.cyd.gameserver.action.skeleton.annotation.ActionController;
import com.cyd.gameserver.action.skeleton.annotation.ActionMethod;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

@Component
@ActionController(StatusCmdModule.cmd)
public class StatusAction {

    @Resource
    StatusService statusService;

    /**
     * 离开场景
     */
    @ActionMethod(StatusCmdModule.leaveScene)
    public void leaveScene(C2ES_EnterScene c2ES_enterScene, FlowContext flowContext) {
        statusService.leaveScene(c2ES_enterScene, flowContext);
    }

    /**
     * 进入场景
     */
    @ActionMethod(StatusCmdModule.enterScene)
    public void enterScene(C2ES_EnterScene c2ES_EnterGame, FlowContext flowContext) {
        statusService.enterScene(c2ES_EnterGame, flowContext);
    }
}
