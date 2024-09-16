package com.cyd.freeworld.login.service;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.cyd.freeworld.api.login.domain.login.dto.LoginDto;
import com.cyd.freeworld.api.login.domain.login.dto.ServerListDto;
import com.cyd.freeworld.api.login.domain.login.enums.ServerStatusEnum;
import com.cyd.freeworld.api.login.domain.login.vo.LoginVo;
import com.cyd.freeworld.api.login.domain.login.vo.ServerListVo;
import com.cyd.freeworld.common.exception.ServiceException;
import com.cyd.freeworld.cache.helper.RedisHelper;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.common.enums.UniqueIdTypeEnum;
import com.cyd.freeworld.common.utils.BeanConvert;
import com.cyd.freeworld.common.utils.UniqueIdUtil;
import com.cyd.freeworld.login.entity.ServerEntity;
import com.cyd.freeworld.login.entity.UserEntity;
import com.cyd.freeworld.login.service.repository.ServerRepository;
import com.cyd.freeworld.login.service.repository.UserRepository;
import jakarta.annotation.Resource;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Resource
    private UserRepository userRepository;

    @Resource
    private ServerRepository serverRepository;

    /**
     * 登录or注册
     *
     * @param loginVo
     * @return
     */
    public LoginDto toLogin(LoginVo loginVo) {
        if (NumericEnum.ZERO.getCode().equals(loginVo.getType())) {
            return register(loginVo);
        } else if (NumericEnum.ONE.getCode().equals(loginVo.getType())) {
            return login(loginVo);
        }
        return null;
    }

    /**
     * 注册
     *
     * @param vo
     * @return
     */
    private LoginDto register(LoginVo vo) {
        //1.把UserName写入UserName集合
        RedisHelper.setSet("freeworld:login:register_userName", vo.getUserName());

        //2.去Mongodb 查询是否存在
        List<UserEntity> userEntities = userRepository.findByUserNameAndIsDelete(vo.getUserName(), NumericEnum.ZERO.getCode());
        //如果DB存在 不能注册
        if (CollectionUtil.isNotEmpty(userEntities)) {
            throw new ServiceException("用户名已存在");
        }

        //3.写入MongoDB
        UserEntity userEntity = BeanConvert.convertObject(vo, UserEntity.class);
        userEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.USER.getCode()));
        userEntity.setIsDelete(NumericEnum.ZERO.getCode());
        userEntity.create();
        userRepository.insert(userEntity);

        return BeanConvert.convertObject(userEntity, LoginDto.class)
                .setServers(serverList(new ServerListVo().setAccountId(userEntity.getId())));
    }

    /**
     * 登录
     *
     * @param vo
     * @return
     */
    private LoginDto login(LoginVo vo) {
        UserEntity userEntity = RedisHelper.hashCacheShell("freeworld:login:login_user", StrUtil.format("{}_{}", vo.getUserName(), vo.getPassword()), UserEntity.class, key -> {
            //去Mongodb 查询是否存在
            String[] split = key.split("_");
            if (NumericEnum.TWO.getCode().equals(split.length)) {
                List<UserEntity> userEntities = userRepository.findByUserNameAndPasswordAndIsDelete(split[0], split[1], NumericEnum.ZERO.getCode());
                if (CollectionUtil.isNotEmpty(userEntities)) {
                    return userEntities.get(0);
                }
            }
            return null;
        });
        if (ObjectUtil.isNull(userEntity)) {
            throw new ServiceException("用户名或密码错误");
        }
        //如果账号存在 并且换了设备 更新设备信息
        if (userEntity != null && (userEntity.getChannelId() != vo.getChannelId() || !userEntity.getDeviceIdentifier().equalsIgnoreCase(vo.getDeviceIdentifier()) || !userEntity.getDeviceModel().equalsIgnoreCase(vo.getDeviceModel()))) {
            userEntity.setChannelId(vo.getChannelId());
            userEntity.setDeviceIdentifier(vo.getDeviceIdentifier());
            userEntity.setDeviceModel(vo.getDeviceModel());

            userRepository.save(userEntity);
            RedisHelper.hashPut("login_user", StrUtil.format("{}_{}", vo.getUserName(), vo.getPassword()), userEntity);
        }

        return BeanConvert.convertObject(userEntity, LoginDto.class)
                .setServers(serverList(new ServerListVo().setAccountId(userEntity.getId())));
    }

    /**
     * 获取所有服务器
     * @param vo
     * @return
     */
    private List<ServerListDto> serverList(ServerListVo vo) {
        try {
            Sort sort = Sort.by("id").descending();
            List<ServerEntity> serverEntities = serverRepository.findAll(sort);
            List<ServerListDto> serverListDtos = new ArrayList<>();
            for (ServerEntity serverEntity : serverEntities) {
                    ServerListDto serverListDto = BeanConvert.convertObject(serverEntity, ServerListDto.class);
                    serverListDto.setStatus(ServerStatusEnum.getDescByStatus(serverEntity.getStatus()));
                    serverListDtos.add(serverListDto);
            }
            return serverListDtos;
        } catch (Exception e) {
            throw new ServiceException("获取服务器列表失败");
        }
    }

    public Boolean insertServer() {
        //写入MongoDB
        ServerEntity serverEntity = new ServerEntity();
        serverEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.SERVER.getCode()));
        serverEntity.setIsDelete(NumericEnum.ZERO.getCode());
        serverEntity.create();

        serverEntity.setName("阿尔托莉雅")
                .setIp("127.0.0.1")
                .setPort(10100)
                .setStatus(1)
                .setRoleCount(1);
        serverRepository.insert(serverEntity);

        serverEntity = new ServerEntity();
        serverEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.SERVER.getCode()));
        serverEntity.setIsDelete(NumericEnum.ZERO.getCode());
        serverEntity.create();

        serverEntity.setName("sakura")
                .setIp("127.0.0.1")
                .setPort(10101)
                .setStatus(2)
                .setRoleCount(2);
        serverRepository.insert(serverEntity);

        serverEntity = new ServerEntity();
        serverEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.SERVER.getCode()));
        serverEntity.setIsDelete(NumericEnum.ZERO.getCode());
        serverEntity.create();

        serverEntity.setName("远坂凛")
                .setIp("127.0.0.1")
                .setPort(10102)
                .setStatus(3)
                .setRoleCount(0);
        serverRepository.insert(serverEntity);

        serverEntity = new ServerEntity();
        serverEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.SERVER.getCode()));
        serverEntity.setIsDelete(NumericEnum.ZERO.getCode());
        serverEntity.create();

        serverEntity.setName("宫园薰")
                .setIp("127.0.0.1")
                .setPort(10103)
                .setStatus(2)
                .setRoleCount(3);
        serverRepository.insert(serverEntity);

        serverEntity = new ServerEntity();
        serverEntity.setId(UniqueIdUtil.getIdByType(UniqueIdTypeEnum.SERVER.getCode()));
        serverEntity.setIsDelete(NumericEnum.ZERO.getCode());
        serverEntity.create();

        serverEntity.setName("贤狼赫萝")
                .setIp("127.0.0.1")
                .setPort(10104)
                .setStatus(1)
                .setRoleCount(2);
        serverRepository.insert(serverEntity);

        return true;
    }
}






























