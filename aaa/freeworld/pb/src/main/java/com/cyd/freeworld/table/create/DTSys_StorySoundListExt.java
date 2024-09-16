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
public class DTSys_StorySoundListExt {
    private static Map<Integer, DTSys_StorySound> map = new HashMap<>();
    private static List<DTSys_StorySound> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_StorySound.bytes", true);
        init(DTSys_StorySoundList.getRootAsDTSys_StorySoundList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_StorySoundList dtsys_storysoundList) {
        int len = dtsys_storysoundList.DTSysStorySoundsLength();
        for (int j = 0; j < len; j++) {
            DTSys_StorySound dtsys_storysound = dtsys_storysoundList.DTSysStorySounds(j);
            if (dtsys_storysound != null) {
                list.add(dtsys_storysound);
                map.put(dtsys_storysound.Id(), dtsys_storysound);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_StorySound getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_StorySound> getList() {
        return list;
    }
}
