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

    private final Map<Byte, IPacketCodec> protocolCodecMap = new HashMap<>();

    public ProtocolCodecHolder() {
        protocolCodecMap.put(Protocol.JSON_SIMPLE_CONTENT.getVersion(), new JsonSimpleContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_HEX_CONTENT.getVersion(), new JsonTextHexContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_BASE64_CONTENT.getVersion(), new JsonTextBase64ContentCodec());
        protocolCodecMap.put(Protocol.JSON_TEXT_BIN_CONTENT.getVersion(), new JsonTextBinContentCodec());
    }

    public void add(Byte protocolVersion, IPacketCodec protocolCodec){
        protocolCodecMap.put(protocolVersion,protocolCodec);
    }

    public void add(IPacketCodec protocolCodec){
        protocolCodecMap.put(protocolCodec.protocolVersion(),protocolCodec);
    }


    public void addAll(Collection<IPacketCodec> protocolCodecs){
        for (IPacketCodec protocolCodec : protocolCodecs) {
            add(protocolCodec);
        }
    }

    public IPacketCodec get(Byte protocolVersion){
        return protocolCodecMap.get(protocolVersion);
    }

    public IPacketCodec get(Protocol protocol){
        return protocolCodecMap.get(protocol.getVersion());
    }

}
