package com.cyd.freeworld.pb.status.s2c;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

/**
 * 服务器返回角色进入场景线消息
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_ReturnRoleEnterSceneLine {

    @Protobuf(fieldType = FieldType.OBJECT, description = "角色列表", order = 1)
    List<ES2C_SceneLineRole_DATA> roleList = new ArrayList<>();
}
