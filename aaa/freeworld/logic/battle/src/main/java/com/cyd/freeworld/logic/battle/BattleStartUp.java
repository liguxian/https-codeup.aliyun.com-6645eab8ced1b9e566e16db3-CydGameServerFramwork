package com.cyd.freeworld.logic.battle;

import com.cyd.freeworld.logic.battle.action.Aaa;
import com.cyd.gameserver.action.skeleton.core.BarSkeleton;
import com.cyd.gameserver.action.skeleton.core.BarSkeletonBuilder;
import com.cyd.gameserver.action.skeleton.kit.LogicServerCreateKit;
import com.cyd.gameserver.bolt.client.AbstractBrokerClientStartup;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.client.BrokerClientBuilder;

public class BattleStartUp extends AbstractBrokerClientStartup {
    @Override
    public BarSkeleton createBarSkeleton() {
        BarSkeletonBuilder builder = LogicServerCreateKit.createBuilder(Aaa.class);
        return builder.build();
    }

    @Override
    public BrokerClientBuilder createBrokerClientBuilder() {
        return BrokerClient.builder()
                .appName("战斗逻辑服");
    }
}
