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
public class DTJobLevelListExt {
    private static Map<Integer, DTJobLevel> map = new HashMap<>();
    private static List<DTJobLevel> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTJobLevel.bytes", true);
        init(DTJobLevelList.getRootAsDTJobLevelList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTJobLevelList dtjoblevelList) {
        int len = dtjoblevelList.DTJobLevelsLength();
        for (int j = 0; j < len; j++) {
            DTJobLevel dtjoblevel = dtjoblevelList.DTJobLevels(j);
            if (dtjoblevel != null) {
                list.add(dtjoblevel);
                map.put(dtjoblevel.Id(), dtjoblevel);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTJobLevel getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTJobLevel> getList() {
        return list;
    }
}
