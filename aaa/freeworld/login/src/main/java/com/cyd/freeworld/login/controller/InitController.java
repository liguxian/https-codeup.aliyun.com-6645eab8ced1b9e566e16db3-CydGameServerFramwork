package com.cyd.freeworld.login.controller;

import com.cyd.freeworld.api.login.domain.login.dto.InitDto;
import com.cyd.freeworld.api.login.domain.login.vo.InitVo;
import com.cyd.freeworld.common.result.GeneralResult;
import com.cyd.freeworld.login.service.InitService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/init")
public class InitController {

    @Resource
    private InitService initService;

    @GetMapping("/sentinel")
    public GeneralResult<String> sentinel(@RequestParam String name) {
        return GeneralResult.success(name);
    }
    @PostMapping(name = "初始化")
    public GeneralResult<InitDto> init(@RequestBody @Validated InitVo vo) {
        return GeneralResult.success(initService.init(vo));
    }
}
