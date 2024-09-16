package com.cyd.gameserver.external.core.netty.pb;

import com.baidu.bjf.remoting.protobuf.FieldType;
import com.baidu.bjf.remoting.protobuf.annotation.Protobuf;
import com.baidu.bjf.remoting.protobuf.annotation.ProtobufClass;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 心跳消息
 */
@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
@ProtobufClass
public class ES2C_Heartbeat {

    @Protobuf(fieldType = FieldType.INT64, description = "请求时间", order = 1)
    long time;

    @Protobuf(fieldType = FieldType.INT64, description = "服务器时间", order = 2)
    long serverTime;
}
