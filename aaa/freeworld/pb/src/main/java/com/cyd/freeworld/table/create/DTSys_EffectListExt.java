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
public class DTSys_EffectListExt {
    private static Map<Integer, DTSys_Effect> map = new HashMap<>();
    private static List<DTSys_Effect> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_Effect.bytes", true);
        init(DTSys_EffectList.getRootAsDTSys_EffectList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_EffectList dtsys_effectList) {
        int len = dtsys_effectList.DTSysEffectsLength();
        for (int j = 0; j < len; j++) {
            DTSys_Effect dtsys_effect = dtsys_effectList.DTSysEffects(j);
            if (dtsys_effect != null) {
                list.add(dtsys_effect);
                map.put(dtsys_effect.Id(), dtsys_effect);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_Effect getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_Effect> getList() {
        return list;
    }
}
