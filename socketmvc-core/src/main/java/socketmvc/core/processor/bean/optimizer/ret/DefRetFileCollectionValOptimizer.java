package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class DefRetFileCollectionValOptimizer extends ProcessorMethodReturn.ValOptimizer {

    @SuppressWarnings("unchecked")
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setResponse(true);

        Collection<File> files = (Collection<File>) returnVal;
        List<SockFile> sockFiles = new ArrayList<>(files.size());

        for (File file : files) {
            sockFiles.add(new SockFile(file));
        }

        SockMultiFile multiFile = new SockMultiFile(sockFiles);
        return new JsonBinPacket(textBody , multiFile);
    }
}
