package com.cyd.freeworld.logic.status.status.handler;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.cmd.StatusCmdModule;
import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.common.RoleTypeEnum;
import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneAoiArea;
import com.cyd.freeworld.pb.status.s2c.ES2C_ReturnSceneLineRoleList;
import com.cyd.freeworld.pb.status.s2c.ES2C_SceneLineRole_DATA;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 场景区域处理器
 */
public class PvpSceneAoiAreaHandler {

    private PvpSceneAoiArea ownerPvpSceneAoiArea;

    public PvpSceneAoiAreaHandler(PvpSceneAoiArea pvpSceneAoiArea) {
        ownerPvpSceneAoiArea = pvpSceneAoiArea;
    }

    public void onUpdate() {
        Iterator<RoleClientBase> iterator = ownerPvpSceneAoiArea.getRoleClientList().iterator();
        while (iterator.hasNext()) {
            RoleClientBase next = iterator.next();
            next.onUpdate();
        }
    }

    /**
     * 获取服务器内的所有该区域和该区域关联区域的角色，包括边界区域的
     */
    public List<RoleClientBase> getAllRoles(Integer roleType) {
        //该区域的
        List<RoleClientBase> roleClientBaseList = ownerPvpSceneAoiArea.getRoleClientList().stream().filter(roleClientBase -> roleType == roleClientBase.getRoleType()).collect(Collectors.toList());
        //关联区域的
        for (Integer connectAoiId : ownerPvpSceneAoiArea.getCurrAOIAreaData().getConnectAreaList()) {
            PvpSceneAoiArea pvpSceneAoiArea = ownerPvpSceneAoiArea.getCurrSceneLine().getAllAoiAreaMap().get(connectAoiId);
            //可能为空，因为关联区域可能在别的服务器且不在本服务器的边界区域
            if(Objects.nonNull(pvpSceneAoiArea)) {
                List<RoleClientBase> collect = pvpSceneAoiArea.getRoleClientList().stream().filter(roleClientBase -> roleType == roleClientBase.getRoleType()).collect(Collectors.toList());
                if(CollectionUtil.isNotEmpty(collect)) {
                    roleClientBaseList.addAll(collect);
                }
            }
        }

        return roleClientBaseList;
    }

    /**
     * 角色加入区域
     * @param role
     */
    public void addRole(RoleClientBase role, FlowContext flowContext) {

        //服务器内的所有该区域和该区域关联区域的玩家
        List<RoleClientBase> allRoles = getAllRoles(RoleTypeEnum.PLAYER.getCode());

        //如果该角色是玩家，且该区域是该服务器内的区域（不是边界的），那么把可见的角色发给该玩家
        if(RoleTypeEnum.PLAYER.getCode().equals(role.getRoleType()) && !ownerPvpSceneAoiArea.isVirtual()) {
            ES2C_ReturnSceneLineRoleList roleListReturn = new ES2C_ReturnSceneLineRoleList();
            for (RoleClientBase roleClientBase : allRoles) {
                ES2C_SceneLineRole_DATA item = ownerPvpSceneAoiArea.getCurrSceneLine().getHandler().getSceneLineRoleData(roleClientBase);

                roleListReturn.getRoleList().add(item);
            }

            if(CollectionUtil.isNotEmpty(roleListReturn.getRoleList())) {
                flowContext.broadcastMe(CmdInfo.of(StatusCmdModule.cmd, StatusCmdModule.returnSceneLineRoleList), roleListReturn);
            }
        }

        //通知服务器内的玩家，有玩家进入场景了，排除掉边界区域的玩家（边界区域的玩家由其所在的服务器通知）
        for (RoleClientBase otherRole : allRoles) {
            if(RoleTypeEnum.PLAYER.getCode().equals(otherRole.getRoleType()) && !otherRole.isVirtual()) {
                ownerPvpSceneAoiArea.getCurrSceneLine().roleEnterSceneLine(role, otherRole, flowContext);
            }
        }

        role.setVirtual(ownerPvpSceneAoiArea.isVirtual());
        ownerPvpSceneAoiArea.getRoleClientList().add(role);
        ownerPvpSceneAoiArea.getCurrSceneLine().getRoleClients().add(role);
    }

    public void removeRole(RoleClientBase role, FlowContext flowContext) {

        //服务器内的所有该区域和该区域关联区域的玩家
        List<RoleClientBase> allRoles = getAllRoles(RoleTypeEnum.PLAYER.getCode());

        //通知服务器内的玩家，有玩家进入场景了，排除掉边界区域的玩家（边界区域的玩家由其所在的服务器通知）
        for (RoleClientBase otherRole : allRoles) {
            if(RoleTypeEnum.PLAYER.getCode().equals(otherRole.getRoleType()) && !otherRole.isVirtual()) {
                ownerPvpSceneAoiArea.getCurrSceneLine().roleLeaveSceneLine(role, otherRole, flowContext);
            }
        }
    }
}
