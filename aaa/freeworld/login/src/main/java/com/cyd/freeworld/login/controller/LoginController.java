package com.cyd.freeworld.login.controller;

import com.cyd.freeworld.api.login.domain.login.dto.LoginDto;
import com.cyd.freeworld.api.login.domain.login.dto.ServerListDto;
import com.cyd.freeworld.api.login.domain.login.vo.LoginVo;
import com.cyd.freeworld.api.login.domain.login.vo.ServerListVo;
import com.cyd.freeworld.common.result.GeneralResult;
import com.cyd.freeworld.login.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Resource
    private UserService userService;

    @PostMapping(name = "用户登录")
    public GeneralResult<LoginDto> toLogin(@RequestBody @Validated LoginVo loginVo) {
        return GeneralResult.success(userService.toLogin(loginVo));
    }

    @GetMapping(value = "/insertServer",name = "添加服务器列表")
    public GeneralResult insertServer() {
        return GeneralResult.success(userService.insertServer());
    }
}
