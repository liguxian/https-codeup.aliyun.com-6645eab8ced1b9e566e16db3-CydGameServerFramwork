package com.cyd.freeworld.api.login.domain.login.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ServerListDto {

    Long id;

    String ip;

    Integer port;

    String status;

    String name;

    Integer roleCount;
}
