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
public class DTBaseRoleListExt {
    private static Map<Integer, DTBaseRole> map = new HashMap<>();
    private static List<DTBaseRole> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTBaseRole.bytes", true);
        init(DTBaseRoleList.getRootAsDTBaseRoleList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTBaseRoleList dtbaseroleList) {
        int len = dtbaseroleList.DTBaseRolesLength();
        for (int j = 0; j < len; j++) {
            DTBaseRole dtbaserole = dtbaseroleList.DTBaseRoles(j);
            if (dtbaserole != null) {
                list.add(dtbaserole);
                map.put(dtbaserole.Id(), dtbaserole);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTBaseRole getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTBaseRole> getList() {
        return list;
    }
}
