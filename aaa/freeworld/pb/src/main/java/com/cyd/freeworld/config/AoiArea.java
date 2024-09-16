package com.cyd.freeworld.config;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AoiArea {

    Integer id;

    Integer sceneId;

    Integer serverId;
}
