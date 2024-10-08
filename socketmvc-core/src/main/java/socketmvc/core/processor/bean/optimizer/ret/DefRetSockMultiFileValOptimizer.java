package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

public class DefRetSockMultiFileValOptimizer extends DefAbstractRetOptimizer<SockMultiFile> {
    @Override
    public IPacket doValue(IContext context, IPacket packet, SockMultiFile returnVal, JsonTextBody responseTextBody) {
        return new JsonBinPacket(responseTextBody, returnVal);
    }
}
