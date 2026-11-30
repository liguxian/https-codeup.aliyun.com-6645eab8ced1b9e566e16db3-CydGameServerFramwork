package com.cyd.freeworld.common.enums;

import com.cyd.gameserver.action.skeleton.core.exception.MsgExceptionInfo;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

/**
 * action 错误码
 */
@Getter
@FieldDefaults(level = AccessLevel.PRIVATE)
public enum MsgErrorInfo implements MsgExceptionInfo {

    CREATE_ROLE_FAIL(10007, "创建角色失败"),
    NICKNAME_EXIST(10008, "昵称已存在"),
    ENTER_GAME_ERROR(10009, "进入游戏失败"),
    ENTER_SCENE_ERROR(10010, "进入场景失败"),
    OFF_LINE_ERROR(10011, "下线失败"),
    ;

    final int code;

    final String msg;

    MsgErrorInfo(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
