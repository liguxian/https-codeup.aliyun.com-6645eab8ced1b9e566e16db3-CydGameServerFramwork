package com.cyd.freeworld.logic.status;

import com.cyd.freeworld.config.ServerConfig;
import com.cyd.freeworld.logic.status.action.StatusAction;
import com.cyd.gameserver.action.skeleton.core.BarSkeleton;
import com.cyd.gameserver.action.skeleton.core.BarSkeletonBuilder;
import com.cyd.gameserver.action.skeleton.kit.LogicServerCreateKit;
import com.cyd.gameserver.bolt.client.AbstractBrokerClientStartup;
import com.cyd.gameserver.bolt.client.processor.RequestBrokerClientModuleMessageClientProcessor;
import com.cyd.gameserver.bolt.client.processor.RequestMessageClientProcessor;
import com.cyd.gameserver.bolt.client.processor.SyncRequestMessageClientProcessor;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.client.BrokerClientBuilder;

public class StatusStartUp extends AbstractBrokerClientStartup {
    @Override
    public BarSkeleton createBarSkeleton() {
        BarSkeletonBuilder builder = LogicServerCreateKit.createBuilder(StatusAction.class);
        return builder.build();
    }

    @Override
    public BrokerClientBuilder createBrokerClientBuilder() {
        return BrokerClient.builder()
                .id(ServerConfig.currServer.getServerId())
                .appName("状态逻辑服");
    }

    /**
     * 注册用户事件
     */
    @Override
    public void registerUserProcessor(BrokerClientBuilder brokerClientBuilder) {
        brokerClientBuilder
                //网关请求客户端模块信息处理器
                .registerUserProcessor(RequestBrokerClientModuleMessageClientProcessor::new)
                //业务请求处理器
                .registerUserProcessor(RequestMessageClientProcessor::new)
                .registerUserProcessor(SyncRequestMessageClientProcessor::new)
        ;
    }
}
