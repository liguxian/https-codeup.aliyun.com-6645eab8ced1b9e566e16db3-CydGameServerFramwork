package com.cyd.freeworld.pb.s2s;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 返回玩家信息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2ES_PullRoleInfo {
    @Protobuf(fieldType = FieldType.INT64, description = "角色编号", order = 1)
    long roleId;

    @Protobuf(fieldType = FieldType.INT32, description = "等级", order = 2)
    int level;

    @Protobuf(fieldType = FieldType.INT32, description = "当前场景编号", order = 3)
    int currSceneId;

    @Protobuf(fieldType = FieldType.INT32, description = "当前区域编号", order = 4)
    int currAoiId;

    @Protobuf(fieldType = FieldType.OBJECT, description = "坐标", order = 5)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 6)
    float rotationY;

    @Protobuf(fieldType = FieldType.INT32, description = "当前HP", order = 7)
    int currHP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大HP", order = 8)
    int maxHP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前MP", order = 9)
    int currMP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大MP", order = 10)
    int maxMP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前怒气", order = 11)
    int currFury;
}
