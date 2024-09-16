package com.cyd.freeworld.table.consts;

public interface SysCode {
    /**
     * 连接超时
     */
     int Connect_TimeOut = 10001;

    /**
     * 签名错误
     */
     int SignError = 10002;

    /**
     * 注册失败 账号已存在
     */
     int Reg_UserNameExists = 10003;

    /**
     * 登录失败 账号错误
     */
     int Login_UnExists = 10004;

    /**
     * 请输入账号
     */
     int Input_UserNameEmpty = 10005;

    /**
     * 请输入密码
     */
     int Input_PwdEmpty = 10006;

    /**
     * 创建角色失败
     */
     int CreateRoleError = 10007;

    /**
     * 昵称已存在
     */
     int NickNameExist = 10008;

    /**
     * 进入游戏失败
     */
     int EnterGameError = 10009;

    /**
     * 进入场景失败
     */
     int EnterSceneError = 10010;

    /**
     * 系统其它错误
     */
     int SystemOtherError = -1000;

}