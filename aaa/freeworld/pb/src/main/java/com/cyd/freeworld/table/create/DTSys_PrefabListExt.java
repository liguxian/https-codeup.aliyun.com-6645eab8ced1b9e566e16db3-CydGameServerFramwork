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
public class DTSys_PrefabListExt {
    private static Map<Integer, DTSys_Prefab> map = new HashMap<>();
    private static List<DTSys_Prefab> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_Prefab.bytes", true);
        init(DTSys_PrefabList.getRootAsDTSys_PrefabList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_PrefabList dtsys_prefabList) {
        int len = dtsys_prefabList.DTSysPrefabsLength();
        for (int j = 0; j < len; j++) {
            DTSys_Prefab dtsys_prefab = dtsys_prefabList.DTSysPrefabs(j);
            if (dtsys_prefab != null) {
                list.add(dtsys_prefab);
                map.put(dtsys_prefab.Id(), dtsys_prefab);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_Prefab getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_Prefab> getList() {
        return list;
    }
}
