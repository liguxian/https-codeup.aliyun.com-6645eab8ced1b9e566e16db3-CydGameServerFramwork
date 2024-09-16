package com.cyd.freeworld.logic.status.status.common;

import lombok.Getter;

/**
 * 角色离开场景线类型
 */
public enum RoleLeaveSceneLineTypeEnum {

    NORMAL(0, "普通"),
    DIE(1, "死亡");

    @Getter
    private Integer code;

    @Getter
    private String desc;

    RoleLeaveSceneLineTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
