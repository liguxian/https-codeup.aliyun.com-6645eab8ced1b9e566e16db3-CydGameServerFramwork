package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.entity.role.RoleBattleInfo;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.List;

/**
 * 角色战斗信息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleBattleData {

    /**
     * 战斗数据
     */
    RoleBattleInfo battleInfo;

    /**
     * 技能列表
     */
    List<Integer> skills;
}
