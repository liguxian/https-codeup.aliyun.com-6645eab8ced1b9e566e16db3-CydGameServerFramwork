package com.cyd.freeworld.logic.role;

import com.cyd.freeworld.config.ServerConfig;
import com.cyd.gameserver.action.skeleton.ext.spring.ActionFactoryBeanForSpring;
import com.cyd.gameserver.bolt.client.BrokerClientApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Hello world!
 */
@SpringBootApplication(scanBasePackages = {"com.cyd.freeworld.logic.role.**", "com.cyd.freeworld.common"})
@EnableMongoRepositories(basePackages = {"com.cyd.freeworld.repository.**", "com.cyd.freeworld.common"})
public class RoleApplication {
    public static void main(String[] args) {
        SpringApplication.run(RoleApplication.class, args);

        RoleStartUp roleStartUp = new RoleStartUp();
        BrokerClientApplication.start(roleStartUp);

        ServerConfig.init();
    }

    @Bean
    public ActionFactoryBeanForSpring actionFactoryBeanForSpring(){
        return ActionFactoryBeanForSpring.me();
    }
}
