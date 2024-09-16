package com.cyd.freeworld.entity.Task;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TaskEntity {

    //任务编号
    Integer TaskId;

    //当前状态
    Byte CurrStatus;
}
