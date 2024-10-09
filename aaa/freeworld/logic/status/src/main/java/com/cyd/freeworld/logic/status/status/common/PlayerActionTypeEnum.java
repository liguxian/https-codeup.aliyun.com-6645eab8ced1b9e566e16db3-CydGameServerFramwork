package com.cyd.freeworld.logic.status.status.common;

import lombok.Getter;

/**
 * 玩家操作类型
 */
public enum PlayerActionTypeEnum {

    CLICK_MOVE(0, "点击移动"),
    SERVER_MOVE(1, "服务器移动"),
    JOYSTICK_MOVE(2, "摇杆移动"),
    JOYSTICK_STOP(3, "摇杆抬起"),
    ;

    @Getter
    private Integer code;

    @Getter
    private String desc;

    PlayerActionTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
