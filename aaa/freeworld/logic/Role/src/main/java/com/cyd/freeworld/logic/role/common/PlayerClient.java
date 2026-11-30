package com.cyd.freeworld.logic.role.common;

import com.cyd.freeworld.entity.role.RoleEntity;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

/**
 * 玩家客户端信息积累
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlayerClient {

    long roleId;

    RoleEntity roleEntity;

    List<String> serverIds = new ArrayList<>();
}
