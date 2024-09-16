package com.cyd.freeworld.pb.role.s2c;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 返回创建角色
 */
@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_CreateRole {

    @Protobuf(fieldType = FieldType.INT64, description = "角色编号", order = 1)
    long roleId;
}
