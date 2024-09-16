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
package com.cyd.gameserver.bolt.core.message;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * 设置 serverIds 的响应
 *
 * @author 渔民小镇
 * @date 2022-01-19
 */
@Data
@Accessors(chain = true)
public class SettingUserServerIdMessageResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = -3776596417948970990L;
    /** true: serverIds 设置成功 */
    boolean success;
    /** 变更后的 serverIds */
    List<Integer> serverIds;

    long endTime;
}
