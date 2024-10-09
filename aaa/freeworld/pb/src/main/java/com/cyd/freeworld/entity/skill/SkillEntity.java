package com.cyd.freeworld.entity.skill;

import lombok.*;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SkillEntity {

    //技能编号
    Integer skillId;

    //当前等级
    Integer currLevel;
}
