package com.cyd.freeworld.pb.role.c2s;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 创建角色
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class C2ES_CreateRole {

    @Protobuf(fieldType = FieldType.INT64, description = "用户账号id", order = 1)
    long userId;

    @Protobuf(fieldType = FieldType.INT32, description = "职业编号", order = 2)
    int jobId;

    @Protobuf(fieldType = FieldType.INT32, description = "性别", order = 3)
    int sex;

    @Protobuf(fieldType = FieldType.STRING, description = "昵称", order = 4)
    String nickName;
}
