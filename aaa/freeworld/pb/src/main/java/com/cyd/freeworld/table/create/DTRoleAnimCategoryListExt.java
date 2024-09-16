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
public class DTRoleAnimCategoryListExt {
    private static Map<Integer, DTRoleAnimCategory> map = new HashMap<>();
    private static List<DTRoleAnimCategory> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTRoleAnimCategory.bytes", true);
        init(DTRoleAnimCategoryList.getRootAsDTRoleAnimCategoryList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTRoleAnimCategoryList dtroleanimcategoryList) {
        int len = dtroleanimcategoryList.DTRoleAnimCategorysLength();
        for (int j = 0; j < len; j++) {
            DTRoleAnimCategory dtroleanimcategory = dtroleanimcategoryList.DTRoleAnimCategorys(j);
            if (dtroleanimcategory != null) {
                list.add(dtroleanimcategory);
                map.put(dtroleanimcategory.Id(), dtroleanimcategory);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTRoleAnimCategory getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTRoleAnimCategory> getList() {
        return list;
    }
}
