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
public class DTSys_UIFormListExt {
    private static Map<Integer, DTSys_UIForm> map = new HashMap<>();
    private static List<DTSys_UIForm> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_UIForm.bytes", true);
        init(DTSys_UIFormList.getRootAsDTSys_UIFormList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_UIFormList dtsys_uiformList) {
        int len = dtsys_uiformList.DTSysUIFormsLength();
        for (int j = 0; j < len; j++) {
            DTSys_UIForm dtsys_uiform = dtsys_uiformList.DTSysUIForms(j);
            if (dtsys_uiform != null) {
                list.add(dtsys_uiform);
                map.put(dtsys_uiform.Id(), dtsys_uiform);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_UIForm getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_UIForm> getList() {
        return list;
    }
}
