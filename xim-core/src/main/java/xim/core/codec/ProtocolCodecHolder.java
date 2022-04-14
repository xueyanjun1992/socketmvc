package xim.core.codec;

import xim.core.packets.basic.Protocol;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * 协议编解码器持有容器
 * @author xueyanjun
 */
public class ProtocolCodecHolder {

    private final static Map<Byte, IPacketCodec> protocolCodecMap = new HashMap<>();


    public static void add(Byte protocolVersion, IPacketCodec protocolCodec){
        protocolCodecMap.put(protocolVersion,protocolCodec);
    }

    public static void add(IPacketCodec protocolCodec){
        protocolCodecMap.put(protocolCodec.protocolVersion(),protocolCodec);
    }


    public static void addAll(Collection<IPacketCodec> protocolCodecs){
        for (IPacketCodec protocolCodec : protocolCodecs) {
            add(protocolCodec);
        }
    }

    public static IPacketCodec get(Byte protocolVersion){
        return protocolCodecMap.get(protocolVersion);
    }

    public static IPacketCodec get(Protocol protocol){
        return protocolCodecMap.get(protocol.getVersion());
    }

    static {
        protocolCodecMap.put(Protocol.JSON_SIMPLE_CONTENT.getVersion(), new JsonSimpleContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_HEX_CONTENT.getVersion(), new JsonTextHexContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_BASE64_CONTENT.getVersion(), new JsonTextBase64ContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_BIN_CONTENT.getVersion(), new JsonTextBinContentCodec());
    }
}
