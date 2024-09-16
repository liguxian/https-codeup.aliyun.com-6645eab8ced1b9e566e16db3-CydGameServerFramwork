package com.cyd.freeworld.logic.status.status.common.fsm;

import lombok.Getter;

/**
 * 角色状态类型
 */
public enum RoleFSMStateEnum {

    NONE(0, "未设置"),
    IDLE(1, "待机"),
    RUN(2, "跑"),
    ATTACK(3, "攻击"),
    HURT(4, "受伤"),
    DIE(5, "死亡")
    ;

    @Getter
    private Integer code;

    @Getter
    private String desc;

    RoleFSMStateEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
