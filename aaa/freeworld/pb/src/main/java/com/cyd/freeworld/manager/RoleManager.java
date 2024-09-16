package com.cyd.freeworld.manager;

import com.cyd.freeworld.cache.helper.RedisHelper;
import com.cyd.freeworld.cache.utils.SpringUtils;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.repository.role.RoleRepository;
import lombok.experimental.UtilityClass;

@UtilityClass
public class RoleManager {

    private static final RoleRepository roleRepository = SpringUtils.getBean("roleRepository", RoleRepository.class);

    /**
     * 获取角色信息
     */
    public RoleEntity getRoleEntity(long roleId) {
        return RedisHelper.hashCacheShell("freeworld:role:getRoleEntity", String.valueOf(roleId), RoleEntity.class, key ->  roleRepository.findByIdAndIsDelete(Long.valueOf(key), NumericEnum.ZERO.getCode()));
    }

    /**
     * 保存角色信息
     */
    public void saveRoleEntity(RoleEntity roleEntity) {
        //先保存到redis
        RedisHelper.hashPut("freeworld:role:getRoleEntity", String.valueOf(roleEntity.getId()), roleEntity);
        //再保存到mongodb
        roleRepository.save(roleEntity);
    }
}
