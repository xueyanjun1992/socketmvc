package xim.core.parser;

import xim.core.packets.basic.Protocol;
import java.util.HashMap;
import java.util.Map;

public class ProtocolParserHolder {

    private final static Map<Byte, IPacketParser> protocolParserMap = new HashMap<>();

    public static void add(Byte protocolVersion, IPacketParser protocolParser){
        protocolParserMap.put(protocolVersion,protocolParser);
    }

    public static IPacketParser get(Byte protocolVersion){
        return protocolParserMap.get(protocolVersion);
    }

    public static IPacketParser get(Protocol protocol){
        return protocolParserMap.get(protocol.getVersion());
    }

    static {
        protocolParserMap.put(Protocol.JSON_SIMPLE_CONTENT.getVersion(), new JsonSimpleContentParser());
        protocolParserMap.put(Protocol.JSON_TEXT_HEX_CONTENT.getVersion(), new JsonTextHexContentParser());
        protocolParserMap.put(Protocol.JSON_TEXT_BASE64_CONTENT.getVersion(), new JsonTextBase64ContentParser());
        protocolParserMap.put(Protocol.JSON_TEXT_BIN_CONTENT.getVersion(), new JsonTextBinContentParser());
    }
}
