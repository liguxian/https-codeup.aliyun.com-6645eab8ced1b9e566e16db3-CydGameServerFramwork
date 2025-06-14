package com.cyd.freeworld.logic.status.status.model.scene;

import cn.hutool.core.collection.CollectionUtil;
import com.cyd.freeworld.logic.status.status.common.RoleClientBase;
import com.cyd.freeworld.logic.status.status.handler.PvpSceneLineHandler;
import com.cyd.freeworld.model.AoiAreaData;
import com.cyd.freeworld.pb.common.Vector3;
import com.cyd.freeworld.table.create.DTPVPSceneMonsterPoint;
import com.cyd.freeworld.table.extCus.DTPVPSceneMonsterPointListExtCus;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import lombok.AccessLevel;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.*;

/**
 * 场景线
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PvpSceneLine {

    /**
     * 场景线编号
     */
    Integer sceneLineId;

    /**
     * 所属场景
     */
    PvpScene ownerPvpScene;

    /**
     * 场景所有区域数据
     */
    Map<Integer, PvpSceneAoiArea> allAoiAreaMap = new HashMap<>();

    /**
     * 场景在该服务器中的区域信息
     * key : aoiId
     */
    Map<Integer, PvpSceneAoiArea> realAoiAreaMap = new HashMap<>();

    /**
     * 场景在该服务器的边界区域信息
     * key : aoiId
     */
    Map<Integer, PvpSceneAoiArea> virtualAoiAreaMap = new HashMap<>();

    /**
     * 角色列表 （玩家 + 怪）
     *
     * @param sceneConfig
     */
    List<RoleClientBase> RoleClients = new ArrayList<>();

    /**
     * 刷怪点字典
     * key : monsterPointId
     */
    Map<Integer, PvpSceneSpawnMonsterPoint> spawnMonsterPointMap = new HashMap<>();

    //到上一帧时间(毫秒)
    float deltaTime = 0;

    /**
     * 场景线处理器
     */
    PvpSceneLineHandler handler = new PvpSceneLineHandler(this);

    public PvpSceneLine(Integer sceneLineId, PvpScene ownerPvpScene) {
        this.sceneLineId = sceneLineId;
        this.ownerPvpScene = ownerPvpScene;

        //初始化场景区域
        initAoiAreaData();

        //初始化刷怪点信息
        initSpawnMonsterPoint();

        //启动线程，同步角色数据
        new Thread(() -> {
            while (true) {
                try {
                    handler.syncStatus();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }).start();
    }

    /**
     * 初始化场景区域
     */
    private void initAoiAreaData() {
        if (CollectionUtil.isNotEmpty(ownerPvpScene.getAllAoiAreaDataList())) {
            for (AoiAreaData aoiAreaData : ownerPvpScene.getAllAoiAreaDataList()) {
                allAoiAreaMap.put(aoiAreaData.getAreaId(), new PvpSceneAoiArea(aoiAreaData, this));
            }
        }

        if (CollectionUtil.isNotEmpty(ownerPvpScene.getRealAoiAreaDataList())) {
            for (AoiAreaData aoiAreaData : ownerPvpScene.getRealAoiAreaDataList()) {
                realAoiAreaMap.put(aoiAreaData.getAreaId(), allAoiAreaMap.get(aoiAreaData.getAreaId()));
            }
        }

        if (CollectionUtil.isNotEmpty(ownerPvpScene.getVirtualAoiAreaDataList())) {
            for (AoiAreaData aoiAreaData : ownerPvpScene.getVirtualAoiAreaDataList()) {
                PvpSceneAoiArea pvpSceneAoiArea = allAoiAreaMap.get(aoiAreaData.getAreaId()).setVirtual(true);
                virtualAoiAreaMap.put(aoiAreaData.getAreaId(), pvpSceneAoiArea);
            }
        }
    }

    /**
     * 初始化刷怪点信息
     */
    private void initSpawnMonsterPoint() {
        List<DTPVPSceneMonsterPoint> monsterPoints = DTPVPSceneMonsterPointListExtCus.getListBySceneId(ownerPvpScene.getCurrSceneConfig().getSceneId());

        for (DTPVPSceneMonsterPoint monsterPoint : monsterPoints) {
            PvpSceneSpawnMonsterPoint pVPSceneSpawnMonsterPoint = new PvpSceneSpawnMonsterPoint(this);
            pVPSceneSpawnMonsterPoint.setId(monsterPoint.Id());
            pVPSceneSpawnMonsterPoint.setMonsterId(monsterPoint.MonsterId());
            pVPSceneSpawnMonsterPoint.setIsFixTime(monsterPoint.IsFixTime());
            pVPSceneSpawnMonsterPoint.setFixTime_Hour(monsterPoint.FixTimeHour());
            pVPSceneSpawnMonsterPoint.setFixTime_Minute(monsterPoint.FixTimeMinute());
            pVPSceneSpawnMonsterPoint.setInterval(monsterPoint.Interval());

            //添加巡逻点
            int len = monsterPoint.PatrolXLength();
            for (int i = 0; i < len; i++) {
                pVPSceneSpawnMonsterPoint.getPatrolPosList().add(new Vector3().setX(monsterPoint.PatrolX(i)).setY(monsterPoint.PatrolY(i)).setZ(monsterPoint.PatrolZ(i)));
            }
            //出生点也是一个巡逻点
            pVPSceneSpawnMonsterPoint.getPatrolPosList().add(new Vector3().setX(monsterPoint.BornPos(1)).setY(monsterPoint.BornPos(2)).setZ(monsterPoint.BornPos(3)));

            spawnMonsterPointMap.put(monsterPoint.Id(), pVPSceneSpawnMonsterPoint);
        }
    }

    // 告诉其他玩家角色进入场景线
    public void roleEnterSceneLine(RoleClientBase roleClient, List<Long> roleIds, FlowContext flowContext) {
        handler.roleEnterSceneLine(roleClient, roleIds, flowContext);
    }

    // 告诉其他玩家角色进入场景线
    public void roleLeaveSceneLine(RoleClientBase roleClient, List<Long> roleIds, FlowContext flowContext) {
        handler.roleLeaveSceneLine(roleClient, roleIds, flowContext);
    }

    /**
     * 根绝角色id获取区域
     *
     * @param roleId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByRoleId(Long roleId) {
        for (PvpSceneAoiArea sceneAoiArea : realAoiAreaMap.values()) {
            for (RoleClientBase roleClientBase : sceneAoiArea.getRoleClientList()) {
                if (roleClientBase.getRoleId() == roleId) {
                    return sceneAoiArea;
                }
            }
        }

        for (PvpSceneAoiArea sceneAoiArea : virtualAoiAreaMap.values()) {
            for (RoleClientBase roleClientBase : sceneAoiArea.getRoleClientList()) {
                if (roleClientBase.getRoleId() == roleId) {
                    return sceneAoiArea;
                }
            }
        }

        return null;
    }

    /**
     * 根绝区域id获取区域
     *
     * @param aoiAreaId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByAoiId(Integer aoiAreaId) {
        for (PvpSceneAoiArea sceneAoiArea : realAoiAreaMap.values()) {
            if (sceneAoiArea.getCurrAOIAreaData().getAreaId() == aoiAreaId) {
                return sceneAoiArea;
            }
        }

        for (PvpSceneAoiArea sceneAoiArea : virtualAoiAreaMap.values()) {
            if (sceneAoiArea.getCurrAOIAreaData().getAreaId() == aoiAreaId) {
                return sceneAoiArea;
            }
        }

        return null;
    }

    /**
     * 根绝角色id和区域id获取区域
     *
     * @param roleId
     * @return
     */
    public PvpSceneAoiArea getSceneAoiByRoleIdAndAoiAreaId(Long roleId, Integer aoiAreaId) {
        PvpSceneAoiArea pvpSceneAoiArea = realAoiAreaMap.get(aoiAreaId);
        if(Objects.isNull(pvpSceneAoiArea)) {
            pvpSceneAoiArea = virtualAoiAreaMap.get(aoiAreaId);
            if(Objects.isNull(pvpSceneAoiArea)) {
                return null;
            }
        }

        for (RoleClientBase roleClientBase : pvpSceneAoiArea.getRoleClientList()) {
            if (roleClientBase.getRoleId() == roleId) {
                return pvpSceneAoiArea;
            }
        }

        return null;
    }
}
