package com.cyd.freeworld.table.extCus;

import com.cyd.freeworld.table.create.DTPVPSceneMonsterPoint;
import com.cyd.freeworld.table.create.DTPVPSceneMonsterPointListExt;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class DTPVPSceneMonsterPointListExtCus {

    //根据场景编号获取刷怪点列表
    public static List<DTPVPSceneMonsterPoint> getListBySceneId(int sceneId) {
        List<DTPVPSceneMonsterPoint> dtPvpSceneMonsterPoints = DTPVPSceneMonsterPointListExt.getList();
        return dtPvpSceneMonsterPoints.stream().filter(dtPvpSceneMonsterPoint -> sceneId == dtPvpSceneMonsterPoint.SceneId()).collect(Collectors.toList());
    }
}
