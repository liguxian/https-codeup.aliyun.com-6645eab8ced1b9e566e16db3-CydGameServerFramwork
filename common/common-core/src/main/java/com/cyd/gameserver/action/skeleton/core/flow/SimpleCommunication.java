package com.cyd.gameserver.action.skeleton.core.flow;

import com.cyd.gameserver.action.skeleton.core.communication.BroadcastContext;
import com.cyd.gameserver.action.skeleton.core.communication.BroadcastOrderContext;
import com.cyd.gameserver.action.skeleton.core.communication.BrokerClientContext;
import com.cyd.gameserver.action.skeleton.core.communication.CommunicationAggregationContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public interface SimpleCommunication extends SimpleBarMessageCreator{
    default BrokerClientContext getBrokerClientContext() {
        return (BrokerClientContext)this.option(FlowAttr.brokerClientContext);
    }

//    private CommunicationAggregationContext aggregationContext() {
//        return (CommunicationAggregationContext)this.option(FlowAttr.aggregationContext);
//    }

    default BroadcastContext getBroadcastContext() {
        return this.getBrokerClientContext().getCommunicationAggregationContext();
    }

//    default BroadcastOrderContext getBroadcastOrderContext() {
//        return this.aggregationContext();
//    }

//    default InvokeModuleContext getInvokeModuleContext() {
//        return this.aggregationContext();
//    }
//
//    default InvokeExternalModuleContext getInvokeExternalModuleContext() {
//        return this.aggregationContext();
//    }
//
//    default <U> CompletableFuture<U> supplyAsync(Supplier<U> supplier) {
//        return CompletableFuture.supplyAsync(supplier, this.getVirtualExecutor());
//    }
}
