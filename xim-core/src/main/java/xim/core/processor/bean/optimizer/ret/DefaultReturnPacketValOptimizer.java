package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.processor.bean.ProcessorMethodReturn;

public class DefaultReturnPacketValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        IPacket returnPacket = (IPacket) returnVal;
        returnPacket.setResponseKey(packet.getResponseKey());
        return returnPacket;
    }
}
