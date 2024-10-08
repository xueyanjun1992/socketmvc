package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.util.Arrays;
import java.util.List;

public class DefRetSockFileArrValOptimizer extends DefAbstractRetOptimizer<SockFile[]> {
    @Override
    public IPacket doValue(IContext context, IPacket packet, SockFile[] files, JsonTextBody responseTextBody) {
        List<SockFile> sockFiles = Arrays.asList(files);
        SockMultiFile multiFile = new SockMultiFile(sockFiles);
        return new JsonBinPacket(responseTextBody , multiFile);
    }
}
