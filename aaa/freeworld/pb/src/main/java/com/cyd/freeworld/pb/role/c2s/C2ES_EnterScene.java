package com.cyd.freeworld.pb.role.c2s;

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
 * 玩家进入场景
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class C2ES_EnterScene {

    @Protobuf(fieldType = FieldType.INT32, description = "场景编号", order = 1)
    int sceneId;

    @Protobuf(fieldType = FieldType.INT32, description = "区域编号", order = 2)
    int aoiId;

    @Protobuf(fieldType = FieldType.OBJECT, description = "坐标", order = 3)
    Vector3 pos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "旋转", order = 4)
    float rotationY;
}
