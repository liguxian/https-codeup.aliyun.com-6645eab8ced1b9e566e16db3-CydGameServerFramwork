package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.logic.status.status.common.fsm.PlayerClientFSMHandler;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

/**
 * 玩家客户端信息积累
 */
@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PlayerClient extends RoleClientBase {

    public PlayerClient() {
        PlayerClientFSMHandler playerClientFSMHandler = new PlayerClientFSMHandler();
        playerClientFSMHandler.init(this);
        setRoleClientFSMHandler(playerClientFSMHandler);
    }

    public Integer getRoleType() {
        return RoleTypeEnum.PLAYER.getCode();
    }

    /**
     * 更新RoleEntity信息
     */
    public void updateRoleEntity() {
        roleEntity.setBattleInfo(battleData.getBattleInfo())
                .setCurrSceneId(currSceneId)
                .setCurrAoiId(currAoiId)
                .setCurrPos(currPos)
                .setRotationY(rotationY)
        ;
    }
}
