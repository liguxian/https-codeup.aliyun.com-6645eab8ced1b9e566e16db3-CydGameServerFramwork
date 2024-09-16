package com.cyd.freeworld.pb.common;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 点坐标
 */
@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class Vector3 {

    @Protobuf(fieldType = FieldType.FLOAT, description = "x值", order = 1)
    float x;

    @Protobuf(fieldType = FieldType.FLOAT, description = "y值", order = 2)
    float y;

    @Protobuf(fieldType = FieldType.FLOAT, description = "x值", order = 3)
    float z;
}
