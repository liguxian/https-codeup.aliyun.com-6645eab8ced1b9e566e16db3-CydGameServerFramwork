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
 * 角色摇杆移动
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class C2ES_JoyStickMove {

    @Protobuf(fieldType = FieldType.OBJECT, description = "当前位置", order = 1)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.OBJECT, description = "移动方向", order = 2)
    Vector3 moveDir;
}
