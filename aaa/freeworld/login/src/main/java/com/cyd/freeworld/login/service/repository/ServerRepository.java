package com.cyd.freeworld.login.service.repository;

import com.cyd.freeworld.login.entity.ServerEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ServerRepository extends MongoRepository<ServerEntity, String> {

    //按区名查询
    List<ServerEntity> findByName(String name);

    //倒序查询所有区服
    List<ServerEntity> findAll(Sort sort);
}
