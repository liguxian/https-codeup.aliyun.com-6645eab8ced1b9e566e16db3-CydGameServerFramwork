package com.cyd.freeworld.table.create;

import com.cyd.freeworld.config.ServerConfig;
import com.cyd.gameserver.common.Utils.IOUtil;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * Create By cyd 
 */
public class DTBuffListExt {
    private static Map<Integer, DTBuff> map = new HashMap<>();
    private static List<DTBuff> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTBuff.bytes", true);
        init(DTBuffList.getRootAsDTBuffList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTBuffList dtbuffList) {
        int len = dtbuffList.DTBuffsLength();
        for (int j = 0; j < len; j++) {
            DTBuff dtbuff = dtbuffList.DTBuffs(j);
            if (dtbuff != null) {
                list.add(dtbuff);
                map.put(dtbuff.Id(), dtbuff);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTBuff getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTBuff> getList() {
        return list;
    }
}
