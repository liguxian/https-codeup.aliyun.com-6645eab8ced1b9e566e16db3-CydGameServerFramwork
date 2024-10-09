package com.cyd.freeworld.logic.status.action;

import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.logic.status.service.StatusService;
import com.cyd.freeworld.pb.role.c2s.C2ES_EnterScene;
import com.cyd.freeworld.pb.status.c2s.C2ES_ClickMove;
import com.cyd.freeworld.pb.status.c2s.C2ES_JoyStickMove;
import com.cyd.freeworld.pb.status.c2s.C2ES_JoyStickStop;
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
    public void enterScene(C2ES_EnterScene c2ES_EnterGame, FlowContext flowContext) throws Exception {
        statusService.enterScene(c2ES_EnterGame, flowContext);
    }

    /**
     * 角色下线
     */
    @ActionMethod(StatusCmdModule.offline)
    public void offline(FlowContext flowContext) {
        statusService.offline(flowContext);
    }

    /**
     * 角色点击移动
     */
    @ActionMethod(StatusCmdModule.clickMove)
    public void clickMove(C2ES_ClickMove c2ES_clickMove, FlowContext flowContext) throws Exception {
        statusService.clickMove(c2ES_clickMove, flowContext);
    }

    /**
     * 角色摇杆移动
     *
     * @param c2ES_JoyStickMove
     * @param flowContext
     */
    @ActionMethod(StatusCmdModule.joyStickMove)
    public void joyStickMove(C2ES_JoyStickMove c2ES_JoyStickMove, FlowContext flowContext) throws Exception {
        statusService.joyStickMove(c2ES_JoyStickMove, flowContext);
    }

    /**
     * 角色摇杆抬起
     *
     * @param c2ES_JoyStickStop
     * @param flowContext
     */
    @ActionMethod(StatusCmdModule.joyStickStop)
    public void joyStickStop(C2ES_JoyStickStop c2ES_JoyStickStop, FlowContext flowContext) throws Exception {
        statusService.joyStickStop(c2ES_JoyStickStop, flowContext);
    }
}
