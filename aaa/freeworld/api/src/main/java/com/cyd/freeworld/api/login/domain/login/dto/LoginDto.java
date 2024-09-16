package com.cyd.freeworld.api.login.domain.login.dto;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LoginDto {
    Long id;

    String userName;

    String password;

    List<ServerListDto> servers;
}
