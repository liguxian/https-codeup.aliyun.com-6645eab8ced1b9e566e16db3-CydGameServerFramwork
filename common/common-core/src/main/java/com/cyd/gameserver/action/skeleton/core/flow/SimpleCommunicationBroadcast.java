package com.cyd.gameserver.action.skeleton.core.flow;

import com.cyd.gameserver.action.skeleton.core.BarMessageKit;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.communication.BroadcastContext;
import com.cyd.gameserver.action.skeleton.core.communication.BroadcastOrderContext;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.ResponseMessage;

import java.util.Collection;
import java.util.Objects;

public interface SimpleCommunicationBroadcast extends SimpleCommunication{

//    private void employTraceId(ResponseMessage responseMessage) {
//        String traceId = this.getHeadMetadata().getTraceId();
//        if (Objects.nonNull(traceId)) {
//            HeadMetadata headMetadata = responseMessage.getHeadMetadata();
//            headMetadata.setTraceId(traceId);
//        }
//
//    }

    private void extractedSourceClientId(ResponseMessage responseMessage, long userId) {
        HeadMetadata responseMessageHeadMetadata = responseMessage.getHeadMetadata();
        if (responseMessageHeadMetadata.getSourceClientId() == 0) {
            HeadMetadata headMetadata = this.getHeadMetadata();
            if (userId == headMetadata.getUserId()) {
                int sourceClientId = headMetadata.getSourceClientId();
                responseMessageHeadMetadata.setSourceClientId(sourceClientId);
            }
        }
    }

    default void broadcastMe(Object bizData) {
        HeadMetadata headMetadata = this.getHeadMetadata();
        CmdInfo cmdInfo = headMetadata.getCmdInfo();
        this.broadcastMe(cmdInfo, bizData);
    }

    default void broadcastMe(CmdInfo cmdInfo, Object bizData) {
        ResponseMessage responseMessage = this.createResponseMessage(cmdInfo, bizData);
        this.broadcastMe(responseMessage);
    }

    default void broadcastMe(ResponseMessage responseMessage) {
        long userId = this.getUserId();
        this.broadcast(responseMessage, userId);
    }

    default void broadcast(CmdInfo cmdInfo, Object bizData) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage);
    }

    default void broadcast(ResponseMessage responseMessage) {
//        this.employTraceId(responseMessage);
        BroadcastContext broadcastContext = this.getBroadcastContext();
        broadcastContext.broadcast(responseMessage);
    }

    default void broadcast(CmdInfo cmdInfo, Object bizData, long userId) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage, userId);
    }

    default void broadcast(final ResponseMessage responseMessage, final long userId) {
//        this.employTraceId(responseMessage);
        this.extractedSourceClientId(responseMessage, userId);
        BroadcastContext broadcastContext = this.getBroadcastContext();
        broadcastContext.broadcast(responseMessage, userId);
    }

    default void broadcast(CmdInfo cmdInfo, Object bizData, Collection<Long> userIdList) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage, userIdList);
    }

    default void broadcast(final ResponseMessage responseMessage, final Collection<Long> userIdList) {
//        this.employTraceId(responseMessage);
        BroadcastContext broadcastContext = this.getBroadcastContext();
        broadcastContext.broadcast(responseMessage, userIdList);
    }

//    default void broadcastOrderMe(Object bizData) {
//        HeadMetadata headMetadata = this.getHeadMetadata();
//        CmdInfo cmdInfo = headMetadata.getCmdInfo();
//        this.broadcastOrderMe(cmdInfo, bizData);
//    }
//
//    default void broadcastOrderMe(CmdInfo cmdInfo, Object bizData) {
//        ResponseMessage responseMessage = this.createResponseMessage(cmdInfo, bizData);
//        this.broadcastOrderMe(responseMessage);
//    }
//
//    default void broadcastOrderMe(ResponseMessage responseMessage) {
//        long userId = this.getUserId();
//        this.broadcastOrder(responseMessage, userId);
//    }

//    default void broadcastOrder(CmdInfo cmdInfo, Object bizData) {
//        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
//        this.broadcastOrder(responseMessage);
//    }
//
//    default void broadcastOrder(final ResponseMessage responseMessage) {
//        this.employTraceId(responseMessage);
//        BroadcastOrderContext broadcastOrderContext = this.getBroadcastOrderContext();
//        broadcastOrderContext.broadcastOrder(responseMessage);
//    }
//
//    default void broadcastOrder(CmdInfo cmdInfo, Object bizData, Collection<Long> userIdList) {
//        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
//        this.broadcastOrder(responseMessage, userIdList);
//    }
//
//    default void broadcastOrder(ResponseMessage responseMessage, Collection<Long> userIdList) {
//        this.employTraceId(responseMessage);
//        BroadcastOrderContext broadcastOrderContext = this.getBroadcastOrderContext();
//        broadcastOrderContext.broadcastOrder(responseMessage, userIdList);
//    }
//
//    default void broadcastOrder(CmdInfo cmdInfo, Object bizData, long userId) {
//        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
//        this.broadcastOrder(responseMessage, userId);
//    }
//
//    default void broadcastOrder(final ResponseMessage responseMessage, final long userId) {
//        this.employTraceId(responseMessage);
//        this.extractedSourceClientId(responseMessage, userId);
//        BroadcastOrderContext broadcastOrderContext = this.getBroadcastOrderContext();
//        broadcastOrderContext.broadcastOrder(responseMessage, userId);
//    }
}
