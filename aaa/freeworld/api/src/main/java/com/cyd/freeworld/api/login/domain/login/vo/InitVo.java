package com.cyd.freeworld.api.login.domain.login.vo;

import com.cyd.freeworld.common.base.BaseVo;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Data
public class InitVo extends BaseVo {

    @NotNull(message = "渠道id不能为空")
    String channelId;

    @NotNull(message = "版本号不能为空")
    String innerVersion;
}
