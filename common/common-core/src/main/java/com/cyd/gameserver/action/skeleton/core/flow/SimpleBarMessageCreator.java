package com.cyd.gameserver.action.skeleton.core.flow;

import com.cyd.gameserver.action.skeleton.core.CmdInfo;
import com.cyd.gameserver.action.skeleton.protocol.HeadMetadata;
import com.cyd.gameserver.action.skeleton.protocol.RequestMessage;
import com.cyd.gameserver.action.skeleton.protocol.ResponseMessage;

import java.util.Objects;

public interface SimpleBarMessageCreator extends SimpleCommon{

    default RequestMessage createRequestMessage(CmdInfo cmdInfo) {
        return this.createRequestMessage(cmdInfo, (Object)null);
    }

    default RequestMessage createRequestMessage(final CmdInfo cmdInfo, final Object data) {
        HeadMetadata headMetadata = this.getHeadMetadata().cloneHeadMetadata().setCmdInfo(cmdInfo);
        RequestMessage requestMessage = new RequestMessage();
        requestMessage.setHeadMetadata(headMetadata);
        if (Objects.nonNull(data)) {
            requestMessage.setData(data);
        }

        return requestMessage;
    }

    default ResponseMessage createResponseMessage(CmdInfo cmdInfo, Object data) {
        Objects.requireNonNull(data);
        HeadMetadata headMetadata = this.getHeadMetadata();
        HeadMetadata headMetadataClone = headMetadata.cloneHeadMetadata().setCmdInfo(cmdInfo).setEndPointClientIds(headMetadata.getEndPointClientIds()).setSourceClientId(headMetadata.getSourceClientId());
        ResponseMessage responseMessage = new ResponseMessage();
        responseMessage.setHeadMetadata(headMetadataClone);
        responseMessage.setData(data);
        return responseMessage;
    }
}
