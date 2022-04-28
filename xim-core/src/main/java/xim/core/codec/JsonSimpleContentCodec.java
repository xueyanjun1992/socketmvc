package xim.core.codec;

import xim.core.exception.DecodeBufferLen0Exception;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.Protocol;
import xim.core.packets.basic.TextBodyObj;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.util.BytesUtils;
import xim.core.util.JsonKit;
import java.nio.ByteBuffer;

public class JsonSimpleContentCodec implements IPacketCodec{

    protected final int HEADER_LENGTH = 5;

    /**
     * 解码
     *
     * @param buffer bytes
     * @return packet
     */
    @Override
    public IPacket decode(ByteBuffer buffer) {
        int position = buffer.position();
        int limit = buffer.limit();
        int readableLength = limit-position;
        // 数据包可读长度小于5，证明数据不够（5代表协议头部有5bytes,1byte协议版本号码，4byte报文内容的长度）
        if (readableLength < HEADER_LENGTH){
            return null;
        }
        byte version = buffer.get(); // 1byte版本号
        int bodyLen = buffer.getInt(); // 消息内容长度
        if (bodyLen <= 0){
            // 抛出协议异常
            throw new DecodeBufferLen0Exception();
        }
        //计算本次需要的数据长度
        int neededLength = HEADER_LENGTH + bodyLen;
        //收到的数据是否足够组包
        int isDataEnough = readableLength - neededLength;

        if (isDataEnough < 0) {
            return null;
        } else { //组包成功
            byte[] bodyBytes = new byte[bodyLen];
            buffer.get(bodyBytes);

            return createPacket(bodyBytes);
        }

    }

    /**
     * 创建协议包
     * @param bodyBytes 文本内容
     * @return packet
     */
    protected IPacket createPacket(byte[] bodyBytes){
        String textBody = BytesUtils.bytesToString(bodyBytes);
        return new JsonSimplePacket(JsonKit.toBean(textBody,JsonObjTextBody.class));
    }

    /**
     * 编码
     *
     * @param packet packet
     * @return bytes
     */
    @Override
    public ByteBuffer encode(IPacket packet) {
        byte version = packet.protocolVersion();
        byte[] bodyBytes = BytesUtils.stringToBytes(packet.getTextBodyAsStr());
        int bodyLength = bodyBytes.length;

        // 总长度 = 1byte协议版本号 + 4byte正文长度 + n byte 正文内容
        int allLength = HEADER_LENGTH +bodyLength;

        ByteBuffer buffer = ByteBuffer.allocate(allLength);
        buffer.put(version); // 1byte协议版本号
        buffer.putInt(bodyLength); // 4 byte 正文长度
        buffer.put(bodyBytes); // n byte 正文内容
        buffer.rewind();
        return buffer;
    }

    /**
     * 当前解析器所属协议
     *
     * @return 协议对象
     */
    @Override
    public byte protocolVersion() {
        return Protocol.JSON_SIMPLE_CONTENT.getVersion();
    }
}
