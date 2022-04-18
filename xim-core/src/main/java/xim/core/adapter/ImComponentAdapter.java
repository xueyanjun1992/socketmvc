package xim.core.adapter;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHandler;
import xim.core.context.IContext;
import xim.core.filter.FilterHandler;
import xim.core.filter.IFilter;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.Protocol;
import xim.core.processor.ProcessorMethodHandler;
import xim.core.processor.bean.ProcessorMethod;
import java.nio.ByteBuffer;
import java.util.List;

public class ImComponentAdapter {


    private final ProcessorMethodHandler processorMethodHandler;
    private final ProtocolCodecHandler protocolCodecHandler;
    private final FilterHandler filterHandler;

    public ImComponentAdapter(ProcessorMethodHandler processorMethodHandler, ProtocolCodecHandler protocolCodecHandler, FilterHandler filterHandler) {
        this.processorMethodHandler = processorMethodHandler;
        this.protocolCodecHandler = protocolCodecHandler;
        this.filterHandler = filterHandler;
    }

    public IPacketCodec identifyCodec(ByteBuffer buffer){
        return identifyCodec(buffer.get(buffer.position()));
    }

    public IPacketCodec  identifyCodec(IPacket packet){
        return identifyCodec(packet.protocolVersion());
    }

    public IPacketCodec identifyCodec(Protocol protocol){
        return protocolCodecHandler.getProtocolCodec(protocol);
    }

    public IPacketCodec identifyCodec(Byte version){
        return protocolCodecHandler.getProtocolCodec(version);
    }

    public ProcessorMethod identifyProcessorMethod(IPacket packet){
        String cmd = packet.getCommand();
        return processorMethodHandler.getProcessorMethod(cmd);
    }

    public List<IFilter> getFilters(IContext context, IPacket packet){
        return filterHandler.getFilters( context,  packet);
    }

}
