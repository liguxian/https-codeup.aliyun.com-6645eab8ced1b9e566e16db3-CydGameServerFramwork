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
public class DTSys_CodeListExt {
    private static Map<Integer, DTSys_Code> map = new HashMap<>();
    private static List<DTSys_Code> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSys_Code.bytes", true);
        init(DTSys_CodeList.getRootAsDTSys_CodeList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSys_CodeList dtsys_codeList) {
        int len = dtsys_codeList.DTSysCodesLength();
        for (int j = 0; j < len; j++) {
            DTSys_Code dtsys_code = dtsys_codeList.DTSysCodes(j);
            if (dtsys_code != null) {
                list.add(dtsys_code);
                map.put(dtsys_code.Id(), dtsys_code);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSys_Code getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSys_Code> getList() {
        return list;
    }
}
