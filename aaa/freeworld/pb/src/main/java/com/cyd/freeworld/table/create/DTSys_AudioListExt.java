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
public class DTSys_AudioListExt {
    private static Map<Integer, DTSys_Audio> map = new HashMap<>();
    private static List<DTSys_Audio> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_Audio.bytes", true);
        init(DTSys_AudioList.getRootAsDTSys_AudioList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_AudioList dtsys_audioList) {
        int len = dtsys_audioList.DTSysAudiosLength();
        for (int j = 0; j < len; j++) {
            DTSys_Audio dtsys_audio = dtsys_audioList.DTSysAudios(j);
            if (dtsys_audio != null) {
                list.add(dtsys_audio);
                map.put(dtsys_audio.Id(), dtsys_audio);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_Audio getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_Audio> getList() {
        return list;
    }
}
