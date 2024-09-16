package com.cyd.freeworld.api.login.domain.login.vo;

import com.cyd.freeworld.common.base.BaseVo;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@FieldDefaults(level = AccessLevel.PRIVATE)
@Accessors(chain = true)
@Data
public class ServerListVo extends BaseVo {

    /**
     * 用户账号
     */
    @NotNull(message = "用户账号不能为空")
    Long accountId;
}
