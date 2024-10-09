package com.cyd.freeworld.config;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ServerScene {

    Integer sceneId;

    String aoiJsonDataPath;

    List<AoiArea> realAoiAreaList;

    List<AoiArea> virtualAoiAreaList;
}
