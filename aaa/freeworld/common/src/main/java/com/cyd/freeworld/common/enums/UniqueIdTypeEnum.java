package com.cyd.freeworld.common.enums;

import lombok.Getter;

@Getter
public enum UniqueIdTypeEnum {

    USER(1, "用户id"),
    SERVER(2, "服务器id"),
    ROLE(3, "角色id"),
    ;

    private final Integer code;

    private final String description;

    UniqueIdTypeEnum(Integer code, String description) {
        this.code = code;
        this.description = description;
    }
}
