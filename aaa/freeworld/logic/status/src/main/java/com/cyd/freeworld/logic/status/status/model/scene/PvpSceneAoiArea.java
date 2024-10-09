package com.cyd.freeworld.logic.status.status.model.scene;

import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.handler.PvpSceneAoiAreaHandler;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.LinkedList;

/**
 * 场景线
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PvpSceneAoiArea {

    /**
     * 当前的区域数据
     */
    AoiAreaData currAOIAreaData;

    //角色列表（玩家 怪）
    LinkedList<RoleClientBase> RoleClientList = new LinkedList<>();

    // 当前场景线
    PvpSceneLine currSceneLine;

    /**
     * 是否是边界区域
     */
    boolean isVirtual;

    /**
     * 区域处理器
     *
     * @param aOIAreaData
     * @param sceneLine
     */
    PvpSceneAoiAreaHandler handler = new PvpSceneAoiAreaHandler(this);

    public PvpSceneAoiArea(AoiAreaData aOIAreaData, PvpSceneLine sceneLine) {
        currAOIAreaData = aOIAreaData;
        currSceneLine = sceneLine;
    }

    public void onUpdate() throws Exception {
        handler.onUpdate();
    }

    /**
     * 角色加入区域
     * @param role
     */
    public void addRole(RoleClientBase role, FlowContext flowContext) {
        handler.addRole(role, flowContext);
    }

    /**
     * 角色离开区域
     * @param role
     */
    public void removeRole(RoleClientBase role, FlowContext flowContext) {
        handler.removeRole(role, flowContext);
    }

    /**
     * 角色移动
     * @param roleClientBase
     * @param targetPos
     * @param moveType
     */
    public void roleMove(RoleClientBase roleClientBase, Vector3 targetPos, Integer moveType, FlowContext flowContext)
    {
        handler.roleMove(roleClientBase, targetPos, moveType, flowContext);
    }

    /**
     * 角色待机
     * @param roleClientBase
     * @param isJoystickStop
     * @param flowContext
     */
    public void roleIdle(RoleClientBase roleClientBase, boolean isJoystickStop, FlowContext flowContext)
    {
        handler.roleIdle(roleClientBase, isJoystickStop, flowContext);
    }
}
