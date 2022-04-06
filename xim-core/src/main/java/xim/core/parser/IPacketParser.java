package xim.core.parser;

import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.basic.Protocol;
import java.nio.ByteBuffer;

/**
 * 协议包解析器
 * @author xueyanjun
 */
public interface IPacketParser {

    /**
     * 将byte数据解析为packet
     * @param buffer bytes
     * @return packet
     */
    IPacket parse(ByteBuffer buffer);

    /**
     * 将packet转换为byte数据
     * @param packet packet
     * @return bytes
     */
    ByteBuffer convert(IPacket packet);

    /**
     * 当前解析器所属协议
     * @return 协议对象
     */
    Protocol protocol();

    /**
     * 是否支持将byte数据解析为packet
     * @param buffer bytes
     * @return 支持返回true,否则false
     */
   default boolean parseSupports(ByteBuffer buffer){
       byte currentVersion = buffer.get(0);
       byte supportVersion = protocol().getVersion();
       return currentVersion == supportVersion;
   }


    /**
     * 是否支持将packet转换为byte数据
     * @param packet packet
     * @return 支持返回true,否则false
     */
    default boolean convertSupports(JsonBasicPacket packet){
        byte currentVersion = packet.protocolVersion();
        byte supportVersion = protocol().getVersion();
        return currentVersion == supportVersion;
    }

}
