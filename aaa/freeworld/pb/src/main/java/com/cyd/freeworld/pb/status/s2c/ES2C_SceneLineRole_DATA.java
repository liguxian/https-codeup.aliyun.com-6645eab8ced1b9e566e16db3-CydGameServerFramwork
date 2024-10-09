package com.cyd.freeworld.pb.status.s2c;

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
 * 服务器返回场景线中角色列表消息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_SceneLineRole_DATA {

    @Protobuf(fieldType = FieldType.INT32, description = "角色类型", order = 1)
    int roleType;

    @Protobuf(fieldType = FieldType.INT64, description = "角色编号", order = 2)
    long roleId;

    @Protobuf(fieldType = FieldType.INT32, description = "基础角色编号职业id或者怪id", order = 3)
    int baseRoleId;

    @Protobuf(fieldType = FieldType.INT32, description = "性别", order = 4)
    int sex;

    @Protobuf(fieldType = FieldType.STRING, description = "昵称", order = 5)
    String nickName;

    @Protobuf(fieldType = FieldType.INT32, description = "等级", order = 6)
    int level;

    @Protobuf(fieldType = FieldType.OBJECT, description = "坐标", order = 7)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 8)
    float rotationY;

    @Protobuf(fieldType = FieldType.OBJECT, description = "移动目标点", order = 9)
    Vector3 targetPos;

    @Protobuf(fieldType = FieldType.INT32, description = "状态", order = 10)
    int status;

    @Protobuf(fieldType = FieldType.INT32, description = "当前HP", order = 11)
    int currHP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大HP", order = 12)
    int maxHP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前MP", order = 13)
    int currMP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大MP", order = 14)
    int maxMP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前怒气", order = 15)
    int currFury;
}
