package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.util.Collection;
import java.util.List;

public class DefRetSockFileCollectionValOptimizer extends ProcessorMethodReturn.ValOptimizer {

    @SuppressWarnings("unchecked")
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setResponse(true);

        Collection<SockFile> files = (Collection<SockFile>) returnVal;

        List<SockFile> sockFiles;
        if (files instanceof List<SockFile>){
            sockFiles = (List<SockFile>) files;
        }else {
            sockFiles = files.stream().toList();
        }

        SockMultiFile multiFile = new SockMultiFile(sockFiles);
        return new JsonBinPacket(textBody , multiFile);
    }
}
