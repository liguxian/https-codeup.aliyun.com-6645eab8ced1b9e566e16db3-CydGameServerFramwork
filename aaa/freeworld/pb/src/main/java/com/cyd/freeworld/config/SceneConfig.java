package com.cyd.freeworld.config;

import com.cyd.freeworld.model.AoiAreaData;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SceneConfig {

    Integer sceneId;

    String aoiJsonDataPath;

    List<AoiAreaData> allAoiAreaList;

    List<AoiAreaData> realAoiAreaList;

    List<AoiAreaData> virtualAoiAreaList;
}
