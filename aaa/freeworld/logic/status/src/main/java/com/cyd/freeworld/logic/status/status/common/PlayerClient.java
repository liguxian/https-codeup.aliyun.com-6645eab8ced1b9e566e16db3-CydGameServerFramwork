package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.logic.status.status.common.fsm.PlayerClientFSMHandler;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.freeworld.logic.status.status.model.scene.PvpScene;
import com.cyd.freeworld.model.AoiAreaData;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 玩家客户端信息积累
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlayerClient extends RoleClientBase {

    public PlayerClient() {
        PlayerClientFSMHandler playerClientFSMHandler = new PlayerClientFSMHandler();
        playerClientFSMHandler.init(this);
        setRoleClientFSMHandler(playerClientFSMHandler);
    }

    public int getRoleType() {
        return RoleTypeEnum.PLAYER.getCode();
    }

    /**
     * 更新RoleEntity信息
     */
    public void updateRoleEntity() {
        //检查角色位置与区域是否匹配
        PvpScene pvpScene = ServerManager.sceneManager.getSceneMap().get(currSceneId);
        AoiAreaData aoi = pvpScene.getAoiByPos(currPos);
        this.setCurrAoiId(aoi.getAreaId());
        roleEntity.setBattleInfo(battleData.getBattleInfo())
                .setCurrSceneId(currSceneId)
                .setCurrAoiId(currAoiId)
                .setCurrPos(currPos)
                .setRotationY(rotationY)
        ;
    }
}
