package com.cyd.freeworld.entity.role;

import com.cyd.freeworld.table.create.DTJobLevel;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RoleBattleInfo {

    /**
     * 最大生命
     */
    int maxHp;

    /**
     * 当前生命
     */
    int currHp;

    /**
     * 最大MP
     */
    int maxMp;

    /**
     * 当前MP
     */
    int currMp;

    /**
     * 最大怒气
     */
    int maxFury;

    /**
     * 当前怒气
     */
    int currFury;

    /**
     * 攻击
     */
    int atk;

    /**
     * 防御
     */
    int def;

    /**
     * 暴击率
     */
    int criticalRate;

    /**
     * 抗暴率
     */
    int criticalResRate;

    /**
     * 暴击强度率
     */
    int criticalStrengthRate;

    /**
     * 格档率
     */
    int blockRate;

    /**
     * 破击率
     */
    int blockResRate;

    /**
     * 格挡强度率
     */
    int blockStrengthRate;

    /**
     * 增伤率
     */
    int injureRate;

    /**
     * 减伤率
     */
    int injureResRate;

    /**
     * 技能伤害率
     */
    int exSkillInjureRate;

    /**
     * 技能抗性率
     */
    int exSkillInjureResRate;

    /**
     * 无视防御率
     */
    int ignoreDefRate;

    public static RoleBattleInfo build(DTJobLevel jobLevel) {
        return new RoleBattleInfo()
                .setMaxHp(jobLevel.HP())
                .setCurrHp(jobLevel.HP())
                .setMaxMp(jobLevel.MP())
                .setCurrMp(jobLevel.MP())
                .setAtk(jobLevel.atk())
                .setDef(jobLevel.def())
                .setCriticalRate(jobLevel.criticalRate())
                .setCriticalResRate(jobLevel.criticalResRate())
                .setCriticalStrengthRate(jobLevel.criticalStrengthRate())
                .setBlockRate(jobLevel.blockRate())
                .setBlockResRate(jobLevel.blockResRate())
                .setBlockStrengthRate(jobLevel.blockStrengthRate())
                .setInjureRate(jobLevel.injureRate())
                .setInjureResRate(jobLevel.injureResRate())
                .setExSkillInjureRate(jobLevel.eXSkillInjureRate())
                .setExSkillInjureResRate(jobLevel.eXSkillInjureResRate())
                .setIgnoreDefRate(jobLevel.IgnoreDefRate());
    }
}
