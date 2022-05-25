package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.processor.bean.ProcessorMethodReturn;

public class DefaultReturnSerializableObjectValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setBody(returnVal);
        return new JsonSimplePacket(textBody);
    }
}
