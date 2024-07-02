package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.io.File;

public class DefRetFileValOptimizer extends ProcessorMethodReturn.ValOptimizer {
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setResponse(true);
        SockFile sockFile = new SockFile((File) returnVal);
        return new JsonBinPacket(textBody , sockFile);
    }
}
