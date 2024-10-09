package com.cyd.freeworld.logic.status.status.model.scene;

import com.cyd.freeworld.logic.status.status.common.MonsterClient;
import com.cyd.freeworld.logic.status.status.handler.PvpSceneSpawnMonsterPointHandler;
import com.cyd.freeworld.pb.common.Vector3;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

/**
 * 刷怪点
 */
@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PvpSceneSpawnMonsterPoint {

    //所属场景线
    PvpSceneLine ownerPVPSceneLine;

    //刷怪点Id
    int id;

    //怪Id
    int monsterId;

    //出生坐标点
    Vector3 bornPos;

    //巡逻点列表
    List<Vector3> patrolPosList =  new ArrayList<>();

    //是否固定时间刷怪（比如20点刷boss）
    Boolean isFixTime;

    int fixTime_Hour;
    int fixTime_Minute;

    //刷怪间隔
    int interval;

    //当前怪
    MonsterClient currMonster;

    //下次产卵时间（怪死亡的时候，设置下次刷怪时间）
    float nextSpawnTime;

    //累计产卵数量（每次产卵数量+1，以后统计用）
    int totalSpawnCount;

    public PvpSceneSpawnMonsterPoint(PvpSceneLine pVPSceneLine) {
        ownerPVPSceneLine = pVPSceneLine;
    }

    //当前的状态同步处理句柄
    private PvpSceneSpawnMonsterPointHandler currHandler = new PvpSceneSpawnMonsterPointHandler(this);

    public void onUpdate()
    {
        currHandler.onUpdate();
    }
}
