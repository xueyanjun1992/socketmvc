package xim.core.codec;

import xim.core.packets.basic.IPacket;

import java.nio.ByteBuffer;

/**
 * packet解编码器
 * @author xueyanjun
 */
public interface IPacketCodec {

    /**
     * 解码
     * @param buffer bytes
     * @return packet
     */
    IPacket decode(ByteBuffer buffer);

    /**
     * 编码
     * @param packet packet
     * @return bytes
     */
    ByteBuffer encode(IPacket packet);
}
