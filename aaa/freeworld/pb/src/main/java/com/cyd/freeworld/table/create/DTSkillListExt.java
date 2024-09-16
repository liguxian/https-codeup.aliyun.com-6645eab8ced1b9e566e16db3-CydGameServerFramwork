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
public class DTSkillListExt {
    private static Map<Integer, DTSkill> map = new HashMap<>();
    private static List<DTSkill> list = new ArrayList<>();

    //region LoadData 加载数据表数据
    /**
     * 加载数据表数据
     */
    public static void loadData() {
        byte[] buffer = IOUtil.getBuffer(ServerConfig.dataTablePath + "/DTSkill.bytes", true);
        init(DTSkillList.getRootAsDTSkillList(ByteBuffer.wrap(buffer)));
     }

    /**
     * 初始化到字典
     */
    public static void init(DTSkillList dtskillList) {
        int len = dtskillList.DTSkillsLength();
        for (int j = 0; j < len; j++) {
            DTSkill dtskill = dtskillList.DTSkills(j);
            if (dtskill != null) {
                list.add(dtskill);
                map.put(dtskill.Id(), dtskill);
            }
        }
    }

    /**
     * 获取数据实体
     * <param name="id"></param>
     */
    public static DTSkill getEntity(int id) {
        return map.get(id);
    }


    /**
     * 获取列表
     */
    public static List<DTSkill> getList() {
        return list;
    }
}
