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
 * 返回玩家请求进入场景
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_EnterSceneApply {

    @Protobuf(fieldType = FieldType.INT32, description = "场景编号", order = 1)
    int sceneId;

    @Protobuf(fieldType = FieldType.INT32, description = "区域编号", order = 2)
    int aoiId;

    @Protobuf(fieldType = FieldType.OBJECT, description = "角色当前坐标", order = 3)
    Vector3 currPos;

    @Protobuf(fieldType = FieldType.FLOAT, description = "角色旋转", order = 4)
    float rotationY;
}
