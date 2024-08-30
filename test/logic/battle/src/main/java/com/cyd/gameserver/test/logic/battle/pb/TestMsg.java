package com.cyd.gameserver.test.logic.battle.pb;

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
public class TestMsg {

    @Protobuf(fieldType = FieldType.STRING, order = 1)
    private String msg;

    public static void main(String[] args) {
        System.out.println(Integer.reverseBytes(687865856));
    }
}
