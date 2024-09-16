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
public class DTSys_SceneListExt {
    private static Map<Integer, DTSys_Scene> map = new HashMap<>();
    private static List<DTSys_Scene> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_Scene.bytes", true);
        init(DTSys_SceneList.getRootAsDTSys_SceneList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_SceneList dtsys_sceneList) {
        int len = dtsys_sceneList.DTSysScenesLength();
        for (int j = 0; j < len; j++) {
            DTSys_Scene dtsys_scene = dtsys_sceneList.DTSysScenes(j);
            if (dtsys_scene != null) {
                list.add(dtsys_scene);
                map.put(dtsys_scene.Id(), dtsys_scene);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_Scene getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_Scene> getList() {
        return list;
    }
}
