package com.cyd.freeworld.logic.status.status.manager;

import com.cyd.freeworld.config.Server;
import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import lombok.experimental.UtilityClass;
import org.jctools.maps.NonBlockingHashMap;

import java.util.Map;

/**
 * 状态服务器管理器
 */
@UtilityClass
public class ServerManager {

    public Map<Long, PlayerClient> playerClientMap = new NonBlockingHashMap<>();

    public SceneManager sceneManager;

    //Buff管理器
    //public static IBuffScriptManager buffScriptManager;

    public void init() {
        //初始化场景管理器
        sceneManager = new SceneManager();
        sceneManager.init();
    }

    /**
     * 检查用户是否已加入状态服中
     */
    public void checkPlayerExists(HeadMetadata headMetadata) {
        Long roleId = headMetadata.getUserId();
        playerClientMap.putIfAbsent(roleId, (PlayerClient) new PlayerClient().setPing((int) (headMetadata.getPing() + (System.currentTimeMillis() - headMetadata.getTime()))).setRoleId(roleId));
    }
}
