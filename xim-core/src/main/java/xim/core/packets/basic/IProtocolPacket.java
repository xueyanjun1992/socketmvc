package xim.core.packets.basic;

import java.io.InputStream;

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

    /**
     * 获取文本段正文内容
     * 将正文内容解析成string返回
     * @return string类型的正文内容
     */
    String getTextBodyAsStr();

    /**
     * 获取文本段正文内容
     * 将正文内容解析成json对象返回
     * @return jsonObj
     */
    TextBodyObject getTextBodyAsObject();

    /**
     * 获取二进制段正文内容
     * @return inputStream
     */
    InputStream getBinBodyAsStream();

    /**
     * 获取二进制段正文内容
     * @return bytes
     */
    byte[] getBinBodyAsBytes();
}
