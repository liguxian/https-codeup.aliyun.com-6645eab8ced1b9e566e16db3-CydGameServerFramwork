package com.cyd.freeworld.entity.role;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SimpleRoleEntity {

    long id;

    /**
     * 账号
     */
    long userId;

    /**
     * 职业
     */
    int jobId;

    /**
     * 性别
     */
    int sex;

    /**
     * 昵称
     */
    String nickName;

    /**
     * 等级
     */
    int level;
}
