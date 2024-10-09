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
 * 服务器返回角色状态修改消息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_ReturnRoleChangeState {

    @Protobuf(fieldType = FieldType.INT64, description = "角色id", order = 1)
    long roleId;

    @Protobuf(fieldType = FieldType.INT32, description = "状态", order = 2)
    int status;

    @Protobuf(fieldType = FieldType.INT32, description = "技能编号", order = 3)
    int skillId;

    @Protobuf(fieldType = FieldType.INT32, description = "技能等级", order = 4)
    int skillLevel;

    @Protobuf(fieldType = FieldType.OBJECT, description = "坐标", order = 5)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 6)
    float rotationY;

    @Protobuf(fieldType = FieldType.OBJECT, description = "目标坐标", order = 7)
    Vector3 targetPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "移动速度", order = 8)
    float runSpeed;

    @Protobuf(fieldType = FieldType.INT32, description = "操作方式", order = 9)
    int actionType;
}
