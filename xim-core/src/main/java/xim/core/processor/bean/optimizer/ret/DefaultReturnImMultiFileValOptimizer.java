package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.io.IOException;

public class DefaultReturnImMultiFileValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getEcho();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setEcho(callback);
        try {
            return new JsonBinPacket(textBody, (ImMultiFile)returnVal);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
