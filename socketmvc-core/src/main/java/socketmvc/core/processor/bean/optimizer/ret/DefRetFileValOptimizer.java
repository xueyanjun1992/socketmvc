package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.util.Collection;

public class DefRetFileValOptimizer extends DefAbstractRetOptimizer<File>{
    @Override
    public IPacket doValue(IContext context, IPacket packet, File returnVal, JsonTextBody responseTextBody) {
        SockFile sockFile = new SockFile(returnVal);
        return new JsonBinPacket(responseTextBody , sockFile);
    }
}
