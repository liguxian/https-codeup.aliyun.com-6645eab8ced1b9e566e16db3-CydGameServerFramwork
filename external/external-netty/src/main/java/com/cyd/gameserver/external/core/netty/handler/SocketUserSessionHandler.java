package com.cyd.gameserver.external.core.netty.handler;

import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import com.cyd.gameserver.bolt.core.aware.BrokerClientAware;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.message.BrokerClientModuleMessage;
import com.cyd.gameserver.common.consts.LogName;
import com.cyd.gameserver.common.kit.CmdKit;
import com.cyd.gameserver.external.core.aware.UserSessionsAware;
import com.cyd.gameserver.external.core.kit.ExternalKit;
import com.cyd.gameserver.external.core.micro.session.UserSessions;
import com.cyd.gameserver.external.core.netty.micro.session.SocketUserSession;
import com.cyd.gameserver.external.core.netty.micro.session.SocketUserSessions;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;

import java.util.Objects;

@ChannelHandler.Sharable
@Slf4j(topic = LogName.ExternalTopic)
public class SocketUserSessionHandler extends ChannelInboundHandlerAdapter implements UserSessionsAware, BrokerClientAware {

    /**
     * session管理器
     */
    SocketUserSessions userSessions;

    @Setter
    BrokerClient brokerClient;

    @Override
    public void setUserSessions(UserSessions<?, ?> userSessions) {
        this.userSessions = (SocketUserSessions) userSessions;
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws InterruptedException {
        //连接时添加到session管理器
        userSessions.add(ctx);
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) {
        //从session管理器中移除
        SocketUserSession userSession = userSessions.getUserSession(ctx);
        userSessions.remove(userSession);

        if(userSession.getUserId() == 0) return;
        //转发到玩家所在状态逻辑服 玩家下线了
        //获取当前brokerClient的id
        BrokerClientModuleMessage brokerClientModuleMessage = brokerClient.getBrokerClientModuleMessage();
        int idHash = brokerClientModuleMessage.getIdHash();

        RequestMessage requestMessage = ExternalKit.createRequestMessage(CmdKit.merge(3, 3), idHash, null);
        userSession.employ(requestMessage);

        try {
            // 请求游戏网关，在由网关转到具体的业务逻辑服
            brokerClient.oneway(requestMessage);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }

    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) {
        log.error(cause.getMessage(), cause);
        // 从 session 管理中移除
        var userSession = this.userSessions.getUserSession(ctx);
        this.userSessions.remove(userSession);
    }
}
