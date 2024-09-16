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
public class DTRoleAnimationListExt {
    private static Map<Integer, DTRoleAnimation> map = new HashMap<>();
    private static List<DTRoleAnimation> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTRoleAnimation.bytes", true);
        init(DTRoleAnimationList.getRootAsDTRoleAnimationList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTRoleAnimationList dtroleanimationList) {
        int len = dtroleanimationList.DTRoleAnimationsLength();
        for (int j = 0; j < len; j++) {
            DTRoleAnimation dtroleanimation = dtroleanimationList.DTRoleAnimations(j);
            if (dtroleanimation != null) {
                list.add(dtroleanimation);
                map.put(dtroleanimation.Id(), dtroleanimation);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTRoleAnimation getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTRoleAnimation> getList() {
        return list;
    }
}
