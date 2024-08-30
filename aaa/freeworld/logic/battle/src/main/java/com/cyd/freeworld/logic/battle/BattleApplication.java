package com.cyd.freeworld.logic.battle;

import com.cyd.gameserver.action.skeleton.ext.spring.ActionFactoryBeanForSpring;
import com.cyd.gameserver.bolt.client.BrokerClientApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

/**
 * Hello world!
 */
@SpringBootApplication
public class BattleApplication {
    public static void main(String[] args) {
        SpringApplication.run(BattleApplication.class, args);

        BattleStartUp battleStartUp = new BattleStartUp();
        BrokerClientApplication.start(battleStartUp);
    }

    @Bean
    public ActionFactoryBeanForSpring actionFactoryBeanForSpring() {
        return ActionFactoryBeanForSpring.me();
    }
}
