package com.cyd.freeworld.logic.status.status.manager;

import com.cyd.freeworld.config.SceneConfig;
import com.cyd.freeworld.config.Server;
import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 场景管理器
 */
@Getter
@Setter
public class SceneManager {

    private Map<Integer, PvpScene> sceneMap = new ConcurrentHashMap<>();

    public void init() {
        for (SceneConfig sceneConfig : ServerConfig.currServer.getScenes()) {
            PvpScene pvpScene = new PvpScene(sceneConfig);
            sceneMap.put(sceneConfig.getSceneId(), pvpScene);
        }
    }

    /**
     * 根据角色id查找其所在区域
     *
     * @param roleId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByRole(long roleId) {
        PlayerClient playerClient = ServerManager.playerClientMap.get(roleId);
        if (Objects.isNull(playerClient)) return null;
        //获取角色所在场景
        PvpScene pvpScene = sceneMap.get(playerClient.getCurrSceneId());
        if (Objects.isNull(pvpScene)) return null;
        return pvpScene.getSceneAoiByRoleIdAndAoiId(roleId, playerClient.getCurrAoiId());
    }

    /**
     * 根据场景id和区域id获取区域
     */
    public PvpSceneAoiArea getSceneAoi(Integer sceneId, Integer aoiId) {
        PvpScene pvpScene = sceneMap.get(sceneId);
        if (Objects.isNull(pvpScene)) return null;
        return pvpScene.getSceneAoiByAoiId(aoiId);
    }

    /**
     * 根据场景id坐标获取区域
     */
    public AoiAreaData getSceneAoi(Integer sceneId, Vector3 pos) {
        PvpScene pvpScene = sceneMap.get(sceneId);

        if (Objects.nonNull(pvpScene)) {
            return pvpScene.getAoiByPos(pos);
        }

        return null;
    }
}
