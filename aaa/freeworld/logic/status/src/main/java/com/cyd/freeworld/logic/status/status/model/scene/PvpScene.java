package com.cyd.freeworld.logic.status.status.model.scene;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.config.SceneConfig;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.table.create.DTSys_Scene;
import com.cyd.freeworld.table.create.DTSys_SceneListExt;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 场景
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PvpScene {

    /**
     * 当前场景配置信息
     */
    SceneConfig currSceneConfig;

    /**
     * 场景表格数据
     */
    DTSys_Scene dtSys_scene;

    /**
     * 场景线
     */
    Map<Integer, PvpSceneLine> sceneLineMap = new HashMap<>();

    /**
     * 场景所有区域数据
     */
    List<AoiAreaData> allAoiAreaDataList;

    /**
     * 场景在该服务器中的区域信息
     * key : sceneId
     */
    List<AoiAreaData> realAoiAreaDataList;

    /**
     * 场景在该服务器的边界区域信息
     * key : sceneId
     */
    List<AoiAreaData> virtualAoiAreaDataList;

    public PvpScene(SceneConfig sceneConfig) {
        currSceneConfig = sceneConfig;
        //获取场景表格数据
        dtSys_scene = DTSys_SceneListExt.getEntity(sceneConfig.getSceneId());
        //获取aoiArea区域数据
        loadAoiAreaData();

        //暂设一个场景线
        sceneLineMap.put(1, new PvpSceneLine(1, this));
    }

    public PvpSceneLine getDefaultPvpSceneLine() {
        return sceneLineMap.get(1);
    }

    /**
     * 加载aoi信息
     */
    private void loadAoiAreaData() {
        allAoiAreaDataList = currSceneConfig.getAllAoiAreaList();
        realAoiAreaDataList = currSceneConfig.getRealAoiAreaList();
        virtualAoiAreaDataList = currSceneConfig.getVirtualAoiAreaList();

        if (CollectionUtil.isNotEmpty(allAoiAreaDataList)) {
            allAoiAreaDataList.forEach(AoiAreaData::Init);
        }
    }

    /**
     * 根据坐标获取区域
     */
    public AoiAreaData getAoiByPos(Vector3 pos) {
        for (AoiAreaData aoiAreaData : allAoiAreaDataList) {
            if (pos.getX() >= aoiAreaData.getTopLeftPos_X() && pos.getX() <= aoiAreaData.getBottomRightPos_X()
                    && pos.getZ() >= aoiAreaData.getBottomRightPos_Z() && pos.getZ() <= aoiAreaData.getTopLeftPos_Z()
            ) {
                return aoiAreaData;
            }
        }

        return null;
    }

    /**
     * pos是否可以到达
     */
    public boolean canArrive(Vector3 pos) {
        AoiAreaData areaData = getAoiByPos(pos);
        if (Objects.isNull(areaData)) return false;

        return areaData.canArrive(pos);
    }

    /**
     * 根据角色id查找其所在区域
     *
     * @param roleId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByRoleId(Long roleId) {
        for (PvpSceneLine sceneLine : sceneLineMap.values()) {
            return sceneLine.getSceneAoiByRoleId(roleId);
        }
        return null;
    }

    /**
     * 根据aoiId获取区域
     */
    public PvpSceneAoiArea getSceneAoiByAoiId(Integer aoiAreaId) {
        for (PvpSceneLine sceneLine : sceneLineMap.values()) {
            return sceneLine.getSceneAoiByAoiId(aoiAreaId);
        }
        return null;
    }

    /**
     * 根据角色id和aoiId查找其所在区域
     *
     * @param roleId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByRoleIdAndAoiId(Long roleId, Integer aoiAreaId) {
        for (PvpSceneLine sceneLine : sceneLineMap.values()) {
            PvpSceneAoiArea pvpSceneAoiArea = sceneLine.getSceneAoiByRoleIdAndAoiAreaId(roleId, aoiAreaId);
            if(Objects.nonNull(pvpSceneAoiArea)) {
                return pvpSceneAoiArea;
            }
        }
        return null;
    }
}
