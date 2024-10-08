package socketmvc.core.packets.basic;

/**
 * 消息协议抽象
 * @author xueyanjun
 */
public interface IProtocolPacket {
    /**
     * 协议版本号
     * @return 协议版本号
     */
    byte protocolVersion();

    /**
     * 协议名称
     * @return 协议名称
     */
    String protocolName();
}
