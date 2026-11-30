package com.cyd.freeworld.logic.role.action;

import com.cyd.freeworld.cmd.RoleCmdModule;
import com.cyd.freeworld.logic.role.service.RoleService;
import com.cyd.freeworld.pb.role.c2s.*;
import com.cyd.freeworld.pb.role.s2c.ES2C_CreateRole;
import com.cyd.freeworld.pb.role.s2c.ES2C_EnterGameComplete;
import com.cyd.freeworld.pb.role.s2c.ES2C_EnterSceneApply;
import com.cyd.freeworld.pb.role.s2c.ES2C_RoleList;
import com.cyd.freeworld.pb.s2s.ES2ES_OffLine;
import com.cyd.gameserver.action.skeleton.annotation.ActionController;
import com.cyd.gameserver.action.skeleton.annotation.ActionMethod;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;

@Component
@ActionController(RoleCmdModule.cmd)
public class RoleAction {

    @Resource
    RoleService roleService;

    /**
     * 查询玩家角色列表
     */
    @ActionMethod(RoleCmdModule.roleList)
    public ES2C_RoleList getRoleList(C2ES_RoleList c2ES_roleList) {
        return roleService.getRoleList(c2ES_roleList);
    }

    /**
     * 创建角色
     */
    @ActionMethod(RoleCmdModule.createRole)
    public ES2C_CreateRole createRole(C2ES_CreateRole c2ES_CreateRole) {
        return roleService.createRole(c2ES_CreateRole);
    }

    /**
     * 进入游戏
     */
    @ActionMethod(RoleCmdModule.enterGame)
    public ES2C_EnterGameComplete enterGame(C2ES_EnterGame c2ES_EnterGame, FlowContext flowContext) {
        return roleService.enterGame(c2ES_EnterGame, flowContext);
    }

    /**
     * 申请进入场景
     */
    @ActionMethod(RoleCmdModule.enterSceneApply)
    public ES2C_EnterSceneApply enterSceneApply(C2ES_EnterSceneApply c2ES_EnterGameApply, FlowContext flowContext) {
        return roleService.enterSceneApply(c2ES_EnterGameApply, flowContext);
    }

    /**
     * 进入场景
     */
    @ActionMethod(RoleCmdModule.enterScene)
    public void enterScene(C2ES_EnterScene c2ES_EnterGame, FlowContext flowContext) {
        roleService.enterScene(c2ES_EnterGame, flowContext);
    }

    /**
     * 状态服通知中心服角色下线
     */
    @ActionMethod(RoleCmdModule.offline)
    public void offline(ES2ES_OffLine es2ES_offLine) {
        roleService.offline(es2ES_offLine);
    }
}
