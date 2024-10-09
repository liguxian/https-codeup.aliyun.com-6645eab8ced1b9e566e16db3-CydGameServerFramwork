package com.cyd.freeworld.pb.status.s2c;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 服务器返回角色进入场景线消息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_ReturnRoleLeaveSceneLine {

    @Protobuf(fieldType = FieldType.INT64, description = "角色id", order = 1)
    long roleId;

    @Protobuf(fieldType = FieldType.INT32, description = "离开场景线原因", order = 2)
    int leaveSceneLineType;
}
