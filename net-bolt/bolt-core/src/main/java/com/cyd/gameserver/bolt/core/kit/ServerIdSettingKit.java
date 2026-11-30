/*
 * ioGame
 * Copyright (C) 2021 - 2023  渔民小镇 （262610965@qq.com、luoyizhu@gmail.com） . All Rights Reserved.
 * # iohao.com . 渔民小镇
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as
 * published by the Free Software Foundation, either version 3 of the
 * License, or (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Affero General Public License for more details.
 *
 * You should have received a copy of the GNU Affero General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package com.cyd.gameserver.bolt.core.kit;

import com.alipay.remoting.exception.RemotingException;
import com.cyd.gameserver.action.skeleton.core.communication.BrokerClientContext;
import com.cyd.gameserver.action.skeleton.core.flow.FlowContext;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowAttr;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.processor.EndPointOperationEnum;
import com.cyd.gameserver.bolt.core.client.BrokerClient;
import com.cyd.gameserver.bolt.core.message.SettingUserServerIdMessage;
import com.cyd.gameserver.bolt.core.message.SettingUserServerIdMessageResponse;
import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Objects;

/**
 * 变更用户 serverId
 * <pre>
 *     用户连接登录编写 文档
 *     https://www.yuque.com/iohao/game/tywkqv
 * </pre>
 *
 * @author 渔民小镇
 * @date 2022-01-19
 */
@Slf4j
@UtilityClass
public class ServerIdSettingKit {
    /**
     * 设置用户的 userId
     * <pre>
     *     玩家真正的登录，只有设置了用户的 id， 才算是验证通过
     * </pre>
     *
     * @param flowContext 业务框架 flow上下文
     * @param serverIds   一般从数据库中获取
     * @return true 变更成功
     */
    public boolean settingServerId(FlowContext flowContext, List<String> serverIds, EndPointOperationEnum operation) {

        if (serverIds == null || serverIds.size() == 0) {
            throw new IllegalArgumentException("serverId不能为空");
        }

        // 这个 userId 一般是首次建立连接时，系统随机分配的临时 id
        HeadMetadata headMetadata = flowContext.getRequest().getHeadMetadata();
        // 一般指用户的 channelId （来源于对外服的 channel 长连接）
        long userId = headMetadata.getUserId();

        SettingUserServerIdMessage serverIdMessage = new SettingUserServerIdMessage()
                .setServerIds(serverIds)
                .setUserId(userId)
                .setSourceClientId(headMetadata.getSourceClientId())
                .setOperation(operation)
                .setStartTime(System.currentTimeMillis());

        if (log.isDebugEnabled()) {
            log.debug("1 逻辑服 {}", serverIdMessage);
        }

        try {
            BrokerClientContext brokerClientContext = flowContext.option(FlowAttr.brokerClientContext);
            BrokerClient brokerClient = (BrokerClient) brokerClientContext;
            // 请求网关 （实际上是请求对外服，让对外服保存 userId）
            SettingUserServerIdMessageResponse settingUserServerIdMessageResponse = (SettingUserServerIdMessageResponse) brokerClient
                    .invokeSync(serverIdMessage);

            if (log.isDebugEnabled()) {
                log.debug("5 逻辑服 {}", settingUserServerIdMessageResponse);
            }

            if (Objects.isNull(settingUserServerIdMessageResponse) || !settingUserServerIdMessageResponse.isSuccess()) {
                return false;
            }

            if (log.isDebugEnabled()) {
                log.debug("~~~~~ consumer time ~~~~~ {}"
                        , settingUserServerIdMessageResponse.getEndTime() - serverIdMessage.getStartTime());
            }

        } catch (RemotingException | InterruptedException e) {
            log.error(e.getMessage(), e);
            return false;
        }

        return true;
    }
}
