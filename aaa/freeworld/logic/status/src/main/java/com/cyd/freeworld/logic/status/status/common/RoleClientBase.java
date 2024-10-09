package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.logic.status.status.common.fsm.IRoleClientFSMHandler;
import com.cyd.freeworld.logic.status.status.common.fsm.RoleFSM;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/**
 * 玩家客户端信息积累
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PROTECTED)
public abstract class RoleClientBase {

    long roleId;

    int monsterId;

    int jobId;

    int sex;

    String nickName;

    int level;

    int ping;

    int currSceneId;

    int currAoiId;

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
    float rotationY;

    RoleEntity roleEntity;

    RoleBattleData battleData;

    /**
     * 角色类型
     */
    int roleType;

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

    /**
     * 玩家移动方式
     */
    int moveType;

    /**
     * 移动的距离
     */
    float moveDis;

    /**
     * 修正速度
     */
    float modifyRunSpeed = 10;

    /**
     * 跑需要的时间
     */
    float runNeedTime;

    /**
     * 当前路径点索引
     */
    int currWayPointIndex;

    /**
     * 移动起始点
     */
    Vector3 runBeginPos;

    /**
     * 移动结束点
     */
    Vector3 runEndPos;

    /**
     * 移动方向
     */
    Vector3 runDir;

    /**
     * 移动速度
     */
    float runSpeed = 10f;

    /**
     * 移动时间
     */
    float runTime;

    /**
     * 转身完毕
     */
    boolean turnComplete;

    Callable onMoveComplete;

    public Integer getBaseRoleId(){
        return RoleTypeEnum.PLAYER.getCode().equals(getRoleType()) ? jobId : monsterId;
    }

    public void onUpdate() throws Exception {
        //迭代状态机
        roleClientFSMHandler.onUpdate();
        roleFSM.onUpdate();
        //todo 检查buff过期
        //todo 迭代buff
    }
}
