package xim.core.parser;

import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonHexPacket;
import xim.core.packets.basic.Protocol;
import xim.core.util.BytesUtils;
import xim.core.util.JsonKit;

import java.nio.ByteBuffer;
import java.util.Optional;

public class JsonTextHexContentParser implements IPacketParser {

    @Override
    public IPacket parse(ByteBuffer buffer) {
        // 1byte 协议版本号
        byte version = buffer.get();
        // 4byte 文本段正文长度
        int textBodyLength = buffer.getInt();
        // 4byte 二进制段正文长度(hex)
        int binBodyLength = buffer.getInt();

        byte[] textBodyBytes = new byte[textBodyLength];
        byte[] binBodyBytes = new byte[binBodyLength];
        buffer.get(textBodyBytes);
        buffer.get(binBodyBytes);
        buffer.position(0);
        return new JsonHexPacket(
                BytesUtils.bytesToString(textBodyBytes),
                BytesUtils.bytesToString(binBodyBytes));
    }

    @Override
    public ByteBuffer convert(IPacket packet) {
        byte version = packet.protocolVersion();
        byte[] textBodyBytes = JsonKit.toJsonBytes(packet.getTextBodyAsObject());
        byte[] binBodyAsBytes = Optional.ofNullable(packet.getBinBodyAsBytes()).orElse(new byte[0]);
        if (binBodyAsBytes.length > 0){
            // 将字节转换成16进制
            String binBodyHex = BytesUtils.bytesToHexString(binBodyAsBytes);
            assert binBodyHex != null;
            binBodyAsBytes = BytesUtils.stringToBytes(binBodyHex);
        }
        // 4byte 文本段正文长度
        int textBodyLength = textBodyBytes.length;
        // 4byte 二进制段正文长度
        int binBodyLength = binBodyAsBytes.length;

        int allLength = 1 + 4 + 4 + textBodyLength + binBodyLength;
        ByteBuffer buffer = ByteBuffer.allocate(allLength);
        buffer.put(version);  // 1byte协议版本号
        buffer.putInt(textBodyLength); // 4byte 文本段正文长度
        buffer.putInt(binBodyLength); // 4byte 二进制段正文长度
        buffer.put(textBodyBytes); // n byte 文本段正文
        buffer.put(binBodyAsBytes); // n byte 二进制段正文
        return buffer;
    }

    public Protocol protocol() {
        return Protocol.JSON_TEXT_HEX_CONTENT;
    }
}
