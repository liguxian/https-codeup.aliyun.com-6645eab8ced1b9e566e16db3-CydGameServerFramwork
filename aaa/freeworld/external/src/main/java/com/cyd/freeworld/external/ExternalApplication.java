package com.cyd.freeworld.external;

import com.cyd.gameserver.external.core.ExternalServer;
import com.cyd.gameserver.external.core.common.ExternalJoinEnum;
import com.cyd.gameserver.external.core.netty.kit.ExternalServerCreateKit;

/**
 * Hello world!
 */
public class ExternalApplication {
    public static void main(String[] args) {
        ExternalServer externalServer = ExternalServerCreateKit.createExternalServer(ExternalJoinEnum.TCP);
        externalServer.startUp();
    }
}
