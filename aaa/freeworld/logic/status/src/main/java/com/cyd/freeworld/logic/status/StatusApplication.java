package com.cyd.freeworld.logic.status;

import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.logic.status.status.manager.ServerManager;
import com.cyd.gameserver.action.skeleton.ext.spring.ActionFactoryBeanForSpring;
import com.cyd.gameserver.bolt.client.BrokerClientApplication;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.client.BrokerClientHelper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

/**
 * Hello world!
 */
@SpringBootApplication(scanBasePackages = {"com.cyd.freeworld.logic.status.**", "com.cyd.freeworld.common"})
@EnableMongoRepositories(basePackages = {"com.cyd.freeworld.repository.**", "com.cyd.freeworld.common"})
public class StatusApplication {
    public static void main(String[] args) {
        SpringApplication.run(StatusApplication.class, args);

        BrokerClient brokerClient = BrokerClientApplication.start(new StatusStartUp());
        BrokerClientHelper.brokerClient = brokerClient;

        ServerConfig.init();
        ServerManager.init();
    }

    @Bean
    public ActionFactoryBeanForSpring actionFactoryBeanForSpring(){
        return ActionFactoryBeanForSpring.me();
    }
}
