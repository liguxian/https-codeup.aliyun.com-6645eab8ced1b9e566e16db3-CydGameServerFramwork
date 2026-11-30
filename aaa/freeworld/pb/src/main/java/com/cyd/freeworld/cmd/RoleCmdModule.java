package com.cyd.freeworld.cmd;

/**
 * 角色模块cmd
 */
public interface RoleCmdModule {
    int cmd = CmdModule.roleCmd;

    /**
     * 玩家角色列表
     */
    int roleList = 1;

    /**
     * 创建角色
     */
    int createRole = 2;

    /**
     * 进入游戏
     */
    int enterGame = 3;

    /**
     * 申请进入场景(无状态服role)
     */
    int enterSceneApply = 4;

    /**
     * 进入场景(无状态服role)
     */
    int enterScene = 5;

    /**
     * 角色下线(无状态服role)
     */
    int offline = 6;
}
