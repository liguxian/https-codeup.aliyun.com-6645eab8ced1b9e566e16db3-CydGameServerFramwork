package com.cyd.freeworld.common.utils;

import lombok.experimental.UtilityClass;

import java.util.List;

@UtilityClass
public class CommonUtils {

    /**
     * 复制对象属性到指定类型对象的相同属性中
     * @param source
     * @param targetClazz
     * @return
     * @param <T>
     */
    public <T> T copy(Object source, Class<T> targetClazz) {
        return BeanConvert.convertObject(source, targetClazz);
    }

    /**
     * 复制对象集合属性到指定类型对象集合的相同属性中
     * @param source
     * @param targetClazz
     * @return
     * @param <T>
     */
    public <T> List<T> copyList(List source, Class<T> targetClazz) {
        return BeanConvert.convertList(source, targetClazz);
    }
}
