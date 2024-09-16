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
public class DTPVPSceneMonsterPointListExt {
    private static Map<Integer, DTPVPSceneMonsterPoint> map = new HashMap<>();
    private static List<DTPVPSceneMonsterPoint> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTPVPSceneMonsterPoint.bytes", true);
        init(DTPVPSceneMonsterPointList.getRootAsDTPVPSceneMonsterPointList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTPVPSceneMonsterPointList dtpvpscenemonsterpointList) {
        int len = dtpvpscenemonsterpointList.DTPVPSceneMonsterPointsLength();
        for (int j = 0; j < len; j++) {
            DTPVPSceneMonsterPoint dtpvpscenemonsterpoint = dtpvpscenemonsterpointList.DTPVPSceneMonsterPoints(j);
            if (dtpvpscenemonsterpoint != null) {
                list.add(dtpvpscenemonsterpoint);
                map.put(dtpvpscenemonsterpoint.Id(), dtpvpscenemonsterpoint);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTPVPSceneMonsterPoint getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTPVPSceneMonsterPoint> getList() {
        return list;
    }
}
