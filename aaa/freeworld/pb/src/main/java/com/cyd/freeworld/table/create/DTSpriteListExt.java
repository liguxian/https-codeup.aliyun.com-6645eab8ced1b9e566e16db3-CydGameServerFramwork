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
public class DTSpriteListExt {
    private static Map<Integer, DTSprite> map = new HashMap<>();
    private static List<DTSprite> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSprite.bytes", true);
        init(DTSpriteList.getRootAsDTSpriteList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSpriteList dtspriteList) {
        int len = dtspriteList.DTSpritesLength();
        for (int j = 0; j < len; j++) {
            DTSprite dtsprite = dtspriteList.DTSprites(j);
            if (dtsprite != null) {
                list.add(dtsprite);
                map.put(dtsprite.Id(), dtsprite);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSprite getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSprite> getList() {
        return list;
    }
}
