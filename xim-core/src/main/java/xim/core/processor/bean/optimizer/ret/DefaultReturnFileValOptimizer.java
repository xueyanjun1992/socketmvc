package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.biz.ImFile;
import xim.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.io.IOException;

public class DefaultReturnFileValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        try {
            ImFile imFile = new ImFile((File) returnVal);
            return new JsonBinPacket(textBody , imFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
