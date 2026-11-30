package com.cyd.freeworld.table.extCus;

import com.cyd.freeworld.table.create.DTJobLevel;
import com.cyd.freeworld.table.create.DTJobLevelListExt;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.Optional;

@UtilityClass
public class DTJobLevelListExtCus {

    /**
     * 根据职业编号和等级获取职业等级信息
     */
    public static DTJobLevel getJobLevel(int jobId, int level) {
        List<DTJobLevel> dtJobLevels = DTJobLevelListExt.getList();
        Optional<DTJobLevel> first = dtJobLevels.stream().filter(dtJobLevel -> dtJobLevel.JobId() == jobId && dtJobLevel.Level() == level).findFirst();
        return first.orElse(null);
    }
}
