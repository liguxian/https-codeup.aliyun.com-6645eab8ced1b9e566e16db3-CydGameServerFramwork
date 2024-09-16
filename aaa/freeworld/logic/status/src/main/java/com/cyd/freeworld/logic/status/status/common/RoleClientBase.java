package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.logic.status.status.common.fsm.IRoleClientFSMHandler;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSM;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

/**
 * 玩家客户端信息积累
 */
@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PROTECTED)
public abstract class RoleClientBase {

    Long roleId;

    Integer monsterId;

    Integer jobId;

    Integer sex;

    String nickName;

    Integer level;

    Integer ping;

    Integer currSceneId;

    Integer currAoiId;

    /**
     * 当前位置
     */
    Vector3 currPos;

    /**
     * 移动目标点
     */
    Vector3 targetPos;

    /**
     * Y轴旋转
     */
    Float rotationY;

    RoleEntity roleEntity;

    RoleBattleData battleData;

    /**
     * 角色类型
     */
    Integer roleType;

    /**
     * 路径点
     */
    List<Vector3> pathPoints = new ArrayList<>();

    /**
     * 是否在边界区域中
     */
    boolean virtual;

    /**
     * 角色状态机
     */
    RoleFSM roleFSM = new RoleFSM(this);

    /**
     * 角色状态机处理器
     */
    IRoleClientFSMHandler roleClientFSMHandler;


    public Integer getBaseRoleId(){
        return RoleTypeEnum.PLAYER.getCode().equals(getRoleType()) ? jobId : monsterId;
    }

    public void onUpdate() {
        //迭代状态机
        roleClientFSMHandler.onUpdate();
        roleFSM.onUpdate();
        //todo 检查buff过期
        //todo 迭代buff
    }
}
