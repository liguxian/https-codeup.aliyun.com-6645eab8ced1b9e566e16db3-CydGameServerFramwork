package com.cyd.freeworld.logic.role.manager;

import com.cyd.freeworld.cache.helper.RedisHelper;
import com.cyd.freeworld.cache.utils.SpringUtils;
import com.cyd.freeworld.common.enums.NumericEnum;
import com.cyd.freeworld.entity.role.RoleEntity;
import com.cyd.freeworld.pb.s2s.ES2ES_OffLine;
import com.cyd.freeworld.repository.role.RoleRepository;
import lombok.experimental.UtilityClass;
import org.jctools.maps.NonBlockingHashMap;

import java.util.Map;

@UtilityClass
public class RoleManager {

    private final RoleRepository roleRepository = SpringUtils.getBean("roleRepository", RoleRepository.class);

    public Map<Long, RoleEntity> roleEntityMap = new NonBlockingHashMap<>();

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

    /**
     * 刷新玩家坐标
     * @param es2ES_offLine 请求参数
     */
    public void updteRoleEntity(ES2ES_OffLine es2ES_offLine) {
        roleEntityMap.get(es2ES_offLine.getRoleId())
                .setCurrPos(es2ES_offLine.getCurrPos())
                .setCurrAoiId(es2ES_offLine.getCurrAoiId())
                .setCurrSceneId(es2ES_offLine.getCurrSceneId())
                .setLevel(es2ES_offLine.getLevel())
                .setRotationY(es2ES_offLine.getRotationY())
                .setCurrSceneId(es2ES_offLine.getCurrSceneId())
                .setCurrSceneId(es2ES_offLine.getCurrSceneId())
        ;
    }
}
