package com.cyd.freeworld.common.config;


import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;

/**
 * @ClassName LongSerializer
 * @Description Long类型返回值序列化器, Long类型如果直接返回前台会有经度丢失,
 * 所以需要转成字符串进行返回,但是对于查询列表时 Page 里面的total 属性因为前台需要按数字进行使用,所以需要仍然保持数字类型
 * @Author lesssugar
 * @Date 2021/4/9 17:04
 */
public class LongSerializer extends JsonSerializer<Long> {

    private LongSerializer(){}

    public static final LongSerializer INSTANCE = new LongSerializer();

    @Override
    public void serialize(Long value, JsonGenerator gen, SerializerProvider serializers) throws IOException {
        String fieldName = gen.getOutputContext().getCurrentName();
        if ("total".equals(fieldName)){
            gen.writeNumber(value);
        }else {
            gen.writeString(value.toString());
        }
    }

}
