package xim.core.parser;

import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.TextBodyObject;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.basic.Protocol;
import xim.core.util.BytesUtils;
import xim.core.util.JsonKit;
import java.nio.ByteBuffer;

public class JsonSimpleContentParser implements IPacketParser {

    @Override
    public JsonSimplePacket parse(ByteBuffer buffer) {
        // 1byte 协议版本号
        byte version = buffer.get();
        // 正文长度
        int bodyLength = buffer.getInt();
        // 正文长度
        //int bodyLength = buffer.capacity()-1;
        byte[] bodyBytes = new byte[bodyLength];
        buffer.get(bodyBytes,0,bodyLength);
        buffer.position(0);

        return new JsonSimplePacket(BytesUtils.bytesToString(bodyBytes));
    }

    @Override
    public ByteBuffer convert(IPacket packet) {
        byte version = packet.protocolVersion();
        TextBodyObject textBodyAsJSON = packet.getTextBodyAsObject();
        byte[] bodyBytes = JsonKit.toJsonBytes(textBodyAsJSON);
        int bodyLength = bodyBytes.length;

        // 总长度 = 1byte协议版本号 + 4byte正文长度 + n byte 正文内容
        int allLength = 1+ 4 +bodyLength;

        ByteBuffer buffer = ByteBuffer.allocate(allLength);
        buffer.put(version); // 1byte协议版本号
        buffer.putInt(bodyLength); // 4 byte 正文长度
        buffer.put(bodyBytes); // n byte 正文内容
        buffer.rewind();
        return buffer;
    }

    @Override
    public Protocol protocol() {
        return Protocol.JSON_SIMPLE_CONTENT;
    }
}
