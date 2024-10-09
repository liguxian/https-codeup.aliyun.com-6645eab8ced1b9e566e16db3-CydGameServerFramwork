package com.cyd.freeworld.logic.status.status.common;

import com.cyd.freeworld.logic.status.status.model.scene.PvpSceneSpawnMonsterPoint;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MonsterClient extends RoleClientBase{

    /**
     * 死亡回调
     */
    //Action OnDie;

    /**
     * 所在刷怪点
     */
    PvpSceneSpawnMonsterPoint currSpawnMonsterPoint;

    /**
     * 进入待机时间
     */
    float nextPatrolTime;

    /**
     * 上一个巡逻点
     */
    int prevPatrolPosIndex;

    /**
     * 是否巡逻中
     */
    boolean isPatrol;

    /**
     * 下次攻击时间
     */
    float nextAttackTime;

    public MonsterClient() {

    }

    public int getRoleType() {
        return RoleTypeEnum.MONSTER.getCode();
    }
}
