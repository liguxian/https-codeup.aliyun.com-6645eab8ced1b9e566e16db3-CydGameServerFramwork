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
package com.cyd.gameserver.external.core.broker.client.processor;

import com.alipay.remoting.AsyncContext;
import com.alipay.remoting.BizContext;
import com.cyd.gameserver.action.skeleton.protocol.processor.EndPointOperationEnum;
import com.cyd.gameserver.bolt.core.common.AbstractAsyncUserProcessor;
import com.cyd.gameserver.bolt.core.common.GlobalConfig;
import com.cyd.gameserver.bolt.core.message.SettingUserServerIdMessage;
import com.cyd.gameserver.bolt.core.message.SettingUserServerIdMessageResponse;
import com.cyd.gameserver.common.consts.LogName;
import com.cyd.gameserver.common.kit.HashKit;
import com.cyd.gameserver.external.core.aware.UserSessionsAware;
import com.cyd.gameserver.external.core.micro.session.UserSessionOption;
import com.cyd.gameserver.external.core.micro.session.UserSessions;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * 设置 userId 的处理器
 *
 * @author 渔民小镇
 * @date 2023-02-21
 */
@Slf4j(topic = LogName.MsgTransferTopic)
public final class SettingUserServerIdMessageExternalProcessor extends AbstractAsyncUserProcessor<SettingUserServerIdMessage>
        implements UserSessionsAware {
    UserSessions<?, ?> userSessions;

    @Override
    public void handleRequest(BizContext bizCtx, AsyncContext asyncCtx, SettingUserServerIdMessage request) {
        EndPointOperationEnum operation = request.getOperation();
        long userId = request.getUserId();

        List<Integer> collect = listLogicServerId(request);

        this.userSessions.ifPresent(userId, userSession -> {
            // 将用户绑定（关联）到游戏逻辑服，所有与该游戏逻辑服相关的请求都由该服务器处理。
            userSession.ifPresent(UserSessionOption.bindingLogicServerIdSet, bindingLogicServerIdSet -> {

                switch (operation) {
                    case APPEND_BINDING:
                        bindingLogicServerIdSet.addAll(collect);
                        break;
                    case COVER_BINDING:
                        bindingLogicServerIdSet.clear();
                        bindingLogicServerIdSet.addAll(collect);
                        break;
                    case REMOVE_BINDING:
                        collect.forEach(bindingLogicServerIdSet::remove);
                    default:
                        bindingLogicServerIdSet.clear();
                }

                int[] data = null;
                if (!bindingLogicServerIdSet.isEmpty()) {
                    data = bindingLogicServerIdSet.stream().mapToInt(Integer::intValue).toArray();
                }

                userSession.option(UserSessionOption.bindingLogicServerIdArray, data);
            });
        });

        SettingUserServerIdMessageResponse response = new SettingUserServerIdMessageResponse();
        response.setSuccess(true);
        response.setEndTime(System.currentTimeMillis());

        asyncCtx.sendResponse(response);

        if (GlobalConfig.isExternalLog()) {
            log.info("3 对外服设置用户id, userId:{}, 真实serverIds:{}", userId, request.getServerIds());
        }
    }

    private List<Integer> listLogicServerId(SettingUserServerIdMessage message) {
        List<String> logicServerIdSet = message.getServerIds();
        if (Objects.isNull(logicServerIdSet)) {
            return Collections.emptyList();
        }

        return logicServerIdSet
                .stream()
                .map(HashKit::hash32)
                .toList();
    }

    @Override
    public String interest() {
        return SettingUserServerIdMessage.class.getName();
    }

    @Override
    public void setUserSessions(UserSessions<?, ?> userSessions) {
        this.userSessions = userSessions;
    }
}
