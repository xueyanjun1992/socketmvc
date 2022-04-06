package xim.core.codec;

import xim.core.packets.basic.IPacket;

import java.nio.ByteBuffer;

public class JsonTextBinContentCodec implements IPacketCodec{

    protected final int HEADER_LENGTH = 9;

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
        int textBodyLen = buffer.getInt(); // 文本内容长度
        int binBodyLen = buffer.getInt(); // 二进制内容长度
        if (textBodyLen <= 0){
            //todo 抛出协议异常
        }
        //计算本次需要的数据长度
        int neededLength = HEADER_LENGTH + textBodyLen + binBodyLen;
        //收到的数据是否足够组包
        int isDataEnough = readableLength - neededLength;

        if (isDataEnough < 0) {
            return null;
        } else { //组包成功
            IPacket imPacket;
            byte[] textBodyBytes = new byte[textBodyLen];
            buffer.get(textBodyBytes);
            byte[] binBodyBytes = new byte[binBodyLen];
            buffer.get(binBodyBytes);

            ByteBuffer packetBuffer = ByteBuffer.allocate(neededLength);
            packetBuffer.put(version);
            packetBuffer.putInt(textBodyLen);
            packetBuffer.putInt(binBodyLen);
            packetBuffer.put(textBodyBytes);
            packetBuffer.put(binBodyBytes);

            imPacket = IPacket.fromByteBuffer(packetBuffer);

            return imPacket;
        }

    }

    /**
     * 编码
     *
     * @param packet packet
     * @return bytes
     */
    @Override
    public ByteBuffer encode(IPacket packet) {
        return IPacket.toByteBuffer(packet);
    }
}
