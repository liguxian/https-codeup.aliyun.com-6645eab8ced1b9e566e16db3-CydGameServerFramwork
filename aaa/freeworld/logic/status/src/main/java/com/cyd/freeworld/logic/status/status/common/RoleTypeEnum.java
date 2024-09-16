package com.cyd.freeworld.logic.status.status.common;

import lombok.Getter;

/**
 * 角色类型
 */
public enum RoleTypeEnum {

    PLAYER(0, "玩家"),
    MONSTER(1, "怪");

    @Getter
    private Integer code;

    @Getter
    private String desc;

    RoleTypeEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
