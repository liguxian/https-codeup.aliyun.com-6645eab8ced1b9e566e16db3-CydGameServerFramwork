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

    /**
     * 角色下线
     */
    int offline = 3;

    /**
     * 角色点击移动
     */
    int clickMove = 4;

    /**
     * 角色摇杆移动
     */
    int joyStickMove = 5;

    /**
     * 角色摇杆抬起
     */
    int joyStickStop = 6;
}
