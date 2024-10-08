package socketmvc.core.processor.bean.optimizer.ret;

import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonTextBody;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class DefRetFileCollectionValOptimizer extends DefAbstractRetOptimizer<Collection<File>> {

    @Override
    public IPacket doValue(IContext context, IPacket packet, Collection<File> files, JsonTextBody responseTextBody) {
        List<SockFile> sockFiles = new ArrayList<>(files.size());
        for (File file : files) {
            sockFiles.add(new SockFile(file));
        }
        SockMultiFile multiFile = new SockMultiFile(sockFiles);
        return new JsonBinPacket(responseTextBody , multiFile);
    }

}
