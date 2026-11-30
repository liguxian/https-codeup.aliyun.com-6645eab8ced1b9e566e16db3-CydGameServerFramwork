package com.cyd.freeworld.logic.status.status.manager;

import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.common.enums.MsgErrorInfo;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.logic.status.status.common.PlayerClient;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.communication.BrokerClientContext;
import com.cyd.gameserver.action.skeleton.core.exception.MsgException;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import lombok.experimental.UtilityClass;
import org.jctools.maps.NonBlockingHashMap;

import java.util.List;
import java.util.Map;

/**
 * 状态服务器管理器
 */
@UtilityClass
public class ServerManager {

    public Map<Long, PlayerClient> playerClientMap = new NonBlockingHashMap<>();

    public SceneManager sceneManager = new SceneManager();

    //Buff管理器
    //public static IBuffScriptManager buffScriptManager;

    public void init() {
        sceneManager.init();
    }

    /**
     * 检查用户是否已加入状态服中
     */
    public void checkPlayerExists(HeadMetadata headMetadata) {
        long roleId = headMetadata.getUserId();
        playerClientMap.putIfAbsent(roleId, (PlayerClient) new PlayerClient().setPing((int) (headMetadata.getPing() + (System.currentTimeMillis() - headMetadata.getTime()))).setRoleId(roleId));
    }

    /**
     * 获取用户
     */
    public PlayerClient getRole(FlowContext flowContext) {
        return getRole(flowContext.getHeadMetadata());
    }

    /**
     * 获取用户
     */
    public PlayerClient getRole(HeadMetadata headMetadata) {
        long roleId = headMetadata.getUserId();
        if (roleId == 0) {
            return null;
        }
        PlayerClient playerClient = getRole(roleId);
        playerClient.setPing((int) (headMetadata.getPing() + (System.currentTimeMillis() - headMetadata.getTime())));
        return playerClient;
    }

    /**
     * 获取用户
     */
    public PlayerClient getRole(long roleId) {
        PlayerClient playerClient = playerClientMap.get(roleId);
        if (playerClient != null) {
            return playerClient;
        }
        playerClientMap.putIfAbsent(roleId, (PlayerClient) new PlayerClient().setRoleId(roleId));
        return playerClientMap.get(roleId);
    }

    /**
     * 从中心服拉取玩家数据
     */
    public void pullRoleInfo(FlowContext flowContext) {
        RequestMessage request = flowContext.getRequest();
        HeadMetadata headMetadata = request.getHeadMetadata();
        BrokerClient brokerClient = (BrokerClient) flowContext.option(FlowAttr.brokerClientContext);
        try {
            RequestMessage requestMessage = request.createRequestMessage(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.leaveScene), c2ES_enterScene);
            requestMessage.getHeadMetadata().setSourceCenterId(headMetadata.getSourceCenterId());
            brokerClient.invokeSync(requestMessage);
        } catch (Exception e) {
            throw new MsgException(MsgErrorInfo.ENTER_SCENE_ERROR);
        }
        RoleEntity roleEntity = RoleManager.getRoleEntity(playerClient.getRoleId());
        playerClient.setRoleEntity(roleEntity)
                .setJobId(roleEntity.getJobId())
                .setNickName(roleEntity.getNickName());
        //加载玩家战斗数据
        loadRoleBattleData(playerClient);
    }
}
