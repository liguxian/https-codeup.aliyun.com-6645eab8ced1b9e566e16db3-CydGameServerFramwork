package com.cyd.freeworld.pb.role.s2c;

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
 * 服务器返回的角色信息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_RoleList_Item {

    @Protobuf(fieldType = FieldType.INT64, description = "角色编号", order = 1)
    long roleId;

    @Protobuf(fieldType = FieldType.INT32, description = "职业编号", order = 2)
    int jobId;

    @Protobuf(fieldType = FieldType.INT32, description = "性别", order = 3)
    int sex;

    @Protobuf(fieldType = FieldType.STRING, description = "昵称", order = 4)
    String nickName;

    @Protobuf(fieldType = FieldType.INT32, description = "等级", order = 5)
    int level;

    @Protobuf(fieldType = FieldType.INT32, description = "当前场景编号", order = 6)
    int currSceneId;

    @Protobuf(fieldType = FieldType.INT32, description = "当前区域编号", order = 7)
    int currAoiId;

    @Protobuf(fieldType = FieldType.OBJECT, description = "坐标", order = 8)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 9)
    float rotationY;

    @Protobuf(fieldType = FieldType.INT32, description = "当前HP", order = 10)
    int currHP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大HP", order = 11)
    int maxHP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前MP", order = 12)
    int currMP;

    @Protobuf(fieldType = FieldType.INT32, description = "最大MP", order = 13)
    int maxMP;

    @Protobuf(fieldType = FieldType.INT32, description = "当前怒气", order = 14)
    int currFury;
}
