package com.cyd.gameserver.action.skeleton.core.communication;

import com.cyd.gameserver.action.skeleton.core.BarMessageKit;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.protocol.ResponseMessage;

import java.util.Collection;

/**
 * 广播通讯上下文
 */
public interface BroadcastContext {

    /**
     * 广播消息给单个用户
     *
     * @param responseMessage
     * @param userId
     */
    void broadcast(ResponseMessage responseMessage, long userId);

    /**
     * 广播消息给指定用户
     */
    void broadcast(ResponseMessage responseMessage, Collection<Long> userIds);

    /**
     * 广播消息给全体用户
     */
    void broadcast(ResponseMessage responseMessage);

    default void broadcast(CmdInfo cmdInfo, Object bizData) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage);
    }

    default void broadcast(CmdInfo cmdInfo, Object bizData, Collection<Long> userIdList) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage, userIdList);
    }

    default void broadcast(CmdInfo cmdInfo, Object bizData, long userId) {
        ResponseMessage responseMessage = BarMessageKit.createResponseMessage(cmdInfo, bizData);
        this.broadcast(responseMessage, userId);
    }
}
