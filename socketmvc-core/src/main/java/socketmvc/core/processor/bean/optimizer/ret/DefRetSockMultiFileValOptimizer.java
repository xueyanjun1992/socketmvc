package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

public class DefRetSockMultiFileValOptimizer extends ProcessorMethodReturn.ValOptimizer {
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setResponse(true);
        return new JsonBinPacket(textBody, (SockMultiFile)returnVal);
    }
}
