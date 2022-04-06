package xim.core.adapter;

import xim.core.codec.IPacketCodec;
import xim.core.codec.ProtocolCodecHolder;
import xim.core.filter.FilterHolder;
import xim.core.filter.IFilter;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.Protocol;
import xim.core.parser.IPacketParser;
import xim.core.parser.ProtocolParserHolder;
import xim.core.processor.ProcessorMethodHolder;
import xim.core.processor.bean.ProcessorMethod;

import java.nio.ByteBuffer;
import java.util.List;

public class ImComponentAdapter {

//   private ProtocolParserHolder protocolParserHolder =  new ProtocolParserHolder();
//   private ProcessorHolder processorHolder =  new ProcessorHolder();

    public static IPacketParser  identifyParser(ByteBuffer buffer){
        return identifyParser(buffer.get(0));
    }

    public static IPacketParser  identifyParser(IPacket packet){
        return identifyParser(packet.protocolVersion());
    }

    public static IPacketParser identifyParser(Protocol protocol){
        return ProtocolParserHolder.get(protocol);
    }

    public static IPacketParser identifyParser(Byte version){
        return ProtocolParserHolder.get(version);
    }


    public static IPacketCodec identifyCodec(ByteBuffer buffer){
        return identifyCodec(buffer.get(0));
    }

    public static IPacketCodec  identifyCodec(IPacket packet){
        return identifyCodec(packet.protocolVersion());
    }

    public static IPacketCodec identifyCodec(Protocol protocol){
        return ProtocolCodecHolder.get(protocol);
    }

    public static IPacketCodec identifyCodec(Byte version){
        return ProtocolCodecHolder.get(version);
    }

    public static ProcessorMethod identifyProcessorMethod(IPacket packet){
        String cmd = packet.getCommand();
        return ProcessorMethodHolder.get(cmd);
    }

    public static List<IFilter> getFilters(){
        return FilterHolder.getAllFilters();
    }



}
