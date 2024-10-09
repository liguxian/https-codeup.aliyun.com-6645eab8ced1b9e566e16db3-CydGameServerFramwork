package com.cyd.freeworld.pb.status.c2s;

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
 * 角色摇杆抬起
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class C2ES_JoyStickStop {

    @Protobuf(fieldType = FieldType.OBJECT, description = "当前位置", order = 1)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 2)
    float rotationY;
}
