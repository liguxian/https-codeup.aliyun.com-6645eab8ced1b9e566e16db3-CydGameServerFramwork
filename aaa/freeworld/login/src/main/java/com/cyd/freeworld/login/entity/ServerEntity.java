package com.cyd.freeworld.login.entity;

import com.cyd.freeworld.common.base.BaseEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import lombok.experimental.FieldDefaults;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * 服务器实体
 */
@Document(collection = "server")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ServerEntity extends BaseEntity {

    String name;

    String ip;

    Integer port;

    // 1爆满 2良好 3维护
    Integer status;

    Integer roleCount;
}
