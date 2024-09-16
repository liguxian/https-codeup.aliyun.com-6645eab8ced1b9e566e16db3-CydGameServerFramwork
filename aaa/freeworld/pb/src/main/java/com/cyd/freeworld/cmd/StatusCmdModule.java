package com.cyd.freeworld.cmd;

/**
 * 状态模块cmd
 */
public interface StatusCmdModule {
    int cmd = CmdModule.statusCmd;

    /**
     * 服务器返回场景线中角色列表消息
     */
    int returnSceneLineRoleList = 0;

    /**
     * 进入场景
     */
    int enterScene = 1;

    /**
     * 离开场景
     */
    int leaveScene = 2;
}
