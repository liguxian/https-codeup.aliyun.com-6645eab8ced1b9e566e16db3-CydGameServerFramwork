package com.cyd.freeworld.repository.role;

import com.cyd.freeworld.entity.role.RoleEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RoleRepository extends MongoRepository<RoleEntity, String> {

    /**
     * 根据账号查询已有角色
     *
     * @param id
     * @return
     */
    List<RoleEntity> findByUserIdAndIsDeleteOrderByUpdateTimeDesc(Long id, Integer isDelete);

    /**
     * 根据昵称查询角色
     *
     * @param nickName
     * @return
     */
    List<RoleEntity> findByNickNameAndIsDelete(String nickName, Integer isDelete);

    /**
     * 根据id查询角色
     *
     * @param id
     * @return
     */
    RoleEntity findByIdAndIsDelete(Long id, Integer isDelete);
}
