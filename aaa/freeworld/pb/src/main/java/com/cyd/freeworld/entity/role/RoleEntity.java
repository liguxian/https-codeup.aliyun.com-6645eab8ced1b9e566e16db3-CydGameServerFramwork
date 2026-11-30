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
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.Indexed;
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
/**
 * Annotation for defining a compound index in MongoDB.
 * This annotation allows to specify a composite index on multiple fields.
 *
 * @param name The name of the index. This name must be unique within the collection.
 * @param def The index definition, specifying the fields to be indexed and their order (1 for ascending, -1 for descending).
 * @param unique Whether the index should enforce uniqueness for the indexed fields.
 */
@CompoundIndex(name = "nickname_delete_idx", def = "{'nickName': 1, 'isDelete': 1}")
@CompoundIndex(name = "userid_delete_idx", def = "{'userId': 1, 'isDelete': 1}")
public class RoleEntity extends BaseEntity {

    /**
     * 账号
     */
    @Indexed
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
    @Indexed(unique = true)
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
