package com.cyd.freeworld.entity.Task;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskEntity {

    //任务编号
    Integer TaskId;

    //当前状态
    Byte CurrStatus;
}
