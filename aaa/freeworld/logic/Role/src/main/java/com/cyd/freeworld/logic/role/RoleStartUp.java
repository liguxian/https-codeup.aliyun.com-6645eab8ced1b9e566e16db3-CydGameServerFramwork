package com.cyd.freeworld.logic.role;

import com.cyd.freeworld.logic.role.action.RoleAction;
import com.cyd.gameserver.action.skeleton.core.BarSkeleton;
import com.cyd.gameserver.action.skeleton.core.BarSkeletonBuilder;
import com.cyd.gameserver.action.skeleton.kit.LogicServerCreateKit;
import com.cyd.gameserver.bolt.client.AbstractBrokerClientStartup;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.client.BrokerClientBuilder;

public class RoleStartUp extends AbstractBrokerClientStartup {
    @Override
    public BarSkeleton createBarSkeleton() {
        BarSkeletonBuilder builder = LogicServerCreateKit.createBuilder(RoleAction.class);
        return builder.build();
    }

    @Override
    public BrokerClientBuilder createBrokerClientBuilder() {
        return BrokerClient.builder()
                .tag("CenterServer")
                .appName("中心服");
    }
}
