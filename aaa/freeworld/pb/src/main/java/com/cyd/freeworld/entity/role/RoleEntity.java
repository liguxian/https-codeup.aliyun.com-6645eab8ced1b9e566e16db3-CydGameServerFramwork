package com.cyd.freeworld.entity.role;

import com.cyd.freeworld.common.base.BaseEntity;
import com.cyd.freeworld.entity.Task.TaskEntity;
import com.cyd.freeworld.entity.skill.SkillEntity;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Document(collection = "role")
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleEntity extends BaseEntity {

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

    /**
     * 当前场景编号
     */
    int currSceneId;

    /**
     * 当前区域编号
     */
    int currAoiId;

    /**
     * 当前位置
     */
    Vector3 currPos;

    /**
     * Y轴旋转
     */
    float rotationY;

    /**
     * 任务列表
     */
    List<TaskEntity> taskList = new ArrayList<>();

    /**
     * 战斗属性实体
     */
    RoleBattleInfo battleInfo = new RoleBattleInfo();

    /**
     * 技能字典
     */
    Map<Integer, SkillEntity> skillDic = new HashMap<>();
}
