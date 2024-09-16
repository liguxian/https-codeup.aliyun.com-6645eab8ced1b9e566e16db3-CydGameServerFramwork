package com.cyd.gameserver.action.skeleton.core.flow;

import com.cyd.gameserver.action.skeleton.core.BarSkeleton;
import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.core.flow.attr.FlowOptionDynamic;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;

public interface SimpleCommon extends FlowOptionDynamic {

    HeadMetadata getHeadMetadata();

    BarSkeleton getBarSkeleton();

    default CmdInfo getCmdInfo() {
        return this.getHeadMetadata().getCmdInfo();
    }

    default long getUserId() {
        return this.getHeadMetadata().getUserId();
    }
}
