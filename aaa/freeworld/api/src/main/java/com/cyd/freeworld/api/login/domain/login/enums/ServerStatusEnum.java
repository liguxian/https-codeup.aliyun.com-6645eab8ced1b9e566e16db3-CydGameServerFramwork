package com.cyd.freeworld.api.login.domain.login.enums;

import lombok.Getter;

@Getter
public enum ServerStatusEnum {

    HOT(1, "爆满"),
    GOOD(2, "良好"),
    MAINTENANCE(3, "维护");
    private Integer status;

    private String desc;

    ServerStatusEnum(Integer status, String desc) {
        this.status = status;
        this.desc = desc;
    }

    public static String getDescByStatus(Integer status) {
        for (ServerStatusEnum value : values()) {
            if(value.status == status) {
                return value.desc;
            }
        }
        return null;
    }
}
