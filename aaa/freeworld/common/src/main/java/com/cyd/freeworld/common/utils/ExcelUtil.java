package com.cyd.freeworld.common.utils;

import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;

import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.*;

public class ExcelUtil {

    /**
     * 将Excel转换为实体类集合
     * @param file          excel文件
     * @param sheetIndex    sheet索引
     * @param startIndex    起始行数（忽略前几行），一般需要忽略到属性名之前
     * @param endIndex      结束行数（忽略最后几行）
     * @param size          集合初始容量（由于ArrayList自动扩容耗费时间，应指定初始容量）
     * @param tClass        转换的实体类class对象
     * @return
     * @param <T>
     */
    public static <T> List<T> dispose(File file, int sheetIndex, int startIndex, int endIndex, int size, Class<T> tClass){
        //用于存储合并单元格的数据
        Map<Integer,Object> tempMap = new HashMap<>();
        //创建指定初始大小的集合
        List<T> list = new ArrayList<>(size);
        ExcelReader reader = cn.hutool.poi.excel.ExcelUtil.getReader(file,sheetIndex-1);
        List<List<Object>> read = reader.read();
        //对集合进行分割，去除开始之前的数据和最后的数据
        read = read.subList(startIndex,read.size()-endIndex);
        read.forEach(o->{
            for (int i = 0; i < o.size(); i++) {
                String s = StrUtil.toString(o.get(i));
                //如果该列的属性值不为空，则放入集合
                if (StrUtil.isNotBlank(s)){
                    tempMap.put(i,s);
                }else {
                    //为空，则从集合中取出上一次存储的值
                    o.set(i,tempMap.get(i));
                }

            }
            try {
                //将处理后的List<Object>对象转换为实体对象
                T t = listObjToEntity(o, tClass);
                list.add(t);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }

        });
        //关闭流
        reader.close();
        return list;
    }

    /**
     * 将List<Object>转换为实体对象
     * @param listObj  List<Object>对象  其中是实体对象的属性值
     * @param tClass    实体的Class对象
     * @return 实体对象
     * @param <T>
     * @throws Exception
     */
    public static <T> T listObjToEntity(List<Object> listObj,Class<T> tClass) throws Exception {
        //通过反射创建对象
        Constructor<T> constructor = tClass.getConstructor();
        T entity = constructor.newInstance();
        for (int i = 0; i < listObj.size(); i++) {
            //获取对象的属性
            Field field = tClass.getDeclaredFields()[i];
            field.setAccessible(true);
            //获取对象的属性值
            Object o = listObj.get(i);
            //获取属性值的Class对象
            Class<?> type = field.getType();
            if (o!=null){
                //将属性值转换为实体类中需要的数据类型
                o = objToAttribute(o,type);
            }
            //设置属性值
            field.set(entity,o);

        }
        return entity;
    }

    /**
     * 将任意数据类型转换为自己需要的数据类型
     * @param o  Object数据类型
     * @param type 需要的数据类型的Class对象
     * @return 转换后的对象
     * @param <T>
     * @throws Exception
     */
    public static <T> T objToAttribute(Object o,Class<T> type)   {
        Object o1;
        try {
            //如果需要的类型为为字符串，则不需要额外处理
            if(type==String.class){
                return (T)o;
            }
            if (type!= Date.class) {
                //通过反射创建对象并赋值
                //日期无法通过字符串生成，但是在读取Excel时已经自动转成Date对象了，所以对日期不需要处理
                Constructor<?> constructor = type.getDeclaredConstructor(String.class);
                constructor.setAccessible(true);
                o1 = constructor.newInstance(o.toString());
            }else {
                o1 = o;
            }
        } catch (Exception e) {
            throw new RuntimeException("非法转换");
        }
        return (T) o1;
    }
}
