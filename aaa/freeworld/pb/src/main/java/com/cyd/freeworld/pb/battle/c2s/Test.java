package com.cyd.freeworld.pb.battle.c2s;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@ProtobufClass
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Test {

    @Protobuf(fieldType = FieldType.STRING, order = 0)
    String msg;
}
