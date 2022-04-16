package xim.core.adapter;

import xim.core.XIM;
import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHolder;
import xim.core.filter.FilterHolder;
import xim.core.filter.IFilter;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.Protocol;
import xim.core.processor.ProcessorMethodHolder;
import xim.core.processor.bean.ProcessorMethod;
import java.nio.ByteBuffer;
import java.util.List;

public class ImComponentAdapter {


    private final ProcessorMethodHolder processorMethodHolder;
    private final ProtocolCodecHolder protocolCodecHolder;
    private final FilterHolder filterHolder;

    public ImComponentAdapter(ProcessorMethodHolder processorMethodHolder, ProtocolCodecHolder protocolCodecHolder, FilterHolder filterHolder) {
        this.processorMethodHolder = processorMethodHolder;
        this.protocolCodecHolder = protocolCodecHolder;
        this.filterHolder = filterHolder;
    }

    public IPacketCodec identifyCodec(ByteBuffer buffer){
        return identifyCodec(buffer.get(buffer.position()));
    }

    public IPacketCodec  identifyCodec(IPacket packet){
        return identifyCodec(packet.protocolVersion());
    }

    public IPacketCodec identifyCodec(Protocol protocol){
        return protocolCodecHolder.get(protocol);
    }

    public IPacketCodec identifyCodec(Byte version){
        return protocolCodecHolder.get(version);
    }

    public ProcessorMethod identifyProcessorMethod(IPacket packet){
        String cmd = packet.getCommand();
        return processorMethodHolder.get(cmd);
    }

    public List<IFilter> getFilters(){
        return filterHolder.getAllFilters();
    }

}
