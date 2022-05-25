package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.biz.ImFile;
import xim.core.processor.bean.ProcessorMethodReturn;

import java.io.IOException;

public class DefaultReturnImFileValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        try {
            return new JsonBinPacket(textBody, (ImFile)returnVal);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
