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
public class DTSys_SceneDetailListExt {
    private static Map<Integer, DTSys_SceneDetail> map = new HashMap<>();
    private static List<DTSys_SceneDetail> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_SceneDetail.bytes", true);
        init(DTSys_SceneDetailList.getRootAsDTSys_SceneDetailList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_SceneDetailList dtsys_scenedetailList) {
        int len = dtsys_scenedetailList.DTSysSceneDetailsLength();
        for (int j = 0; j < len; j++) {
            DTSys_SceneDetail dtsys_scenedetail = dtsys_scenedetailList.DTSysSceneDetails(j);
            if (dtsys_scenedetail != null) {
                list.add(dtsys_scenedetail);
                map.put(dtsys_scenedetail.Id(), dtsys_scenedetail);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_SceneDetail getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_SceneDetail> getList() {
        return list;
    }
}
