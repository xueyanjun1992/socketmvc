package socketmvc.client;

import org.tio.client.intf.TioClientHandler;
import org.tio.core.ChannelContext;
import org.tio.core.TioConfig;
import org.tio.core.exception.TioDecodeException;
import org.tio.core.intf.Packet;
//import socketmvc.core.adapter.ImComponentAdapter;
import socketmvc.core.packets.IOPacket;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.basic.impl.JsonSimplePacket;
import socketmvc.core.packets.biz.BeatHeartMessage;
import socketmvc.core.util.JsonKit;

import java.nio.ByteBuffer;

public class XimClientHandler implements TioClientHandler {
    /**
     * 解码：把接收到的ByteBuffer，解码成应用可以识别的业务消息包
     * 总的消息结构：消息头 + 消息体
     * 消息头结构：    4个字节，存储消息体的长度
     * 消息体结构：   对象的json串的byte[]
     */
    @Override
    public IOPacket decode(ByteBuffer buffer, int limit, int position, int readableLength, ChannelContext channelContext) throws TioDecodeException {
//        if (readableLength < 1){
//            return null;
//        }
//        // 解析调用各种类型的packet ，调用对应的decode
//        IPacket iPacket = ImComponentAdapter.identifyCodec(buffer.get(position)).decode(buffer);
//
//        if (iPacket != null){
//            return new IOPacket(iPacket);
//        }

        return null;
    }

    /**
     * 编码：把业务消息包编码为可以发送的ByteBuffer
     * 总的消息结构：消息头 + 消息体
     * 消息头结构：    4个字节，存储消息体的长度
     * 消息体结构：   对象的json串的byte[]
     */
    @Override
    public ByteBuffer encode(Packet packet, TioConfig tioConfig, ChannelContext channelContext) {
        IOPacket ioPacket = (IOPacket) packet;
        IPacket iPacket = ioPacket.getPacket();
        // 解析调用各种类型的packet ，调用对应的encode
       // return ImComponentAdapter.identifyCodec(iPacket).encode(iPacket);
        return null;
    }

    /**
     * 处理消息
     */
    @Override
    public void handler(Packet packet, ChannelContext channelContext) throws Exception {
        IOPacket helloPacket = (IOPacket) packet;
        IPacket packet1 = helloPacket.getPacket();
        if (packet1 != null) {
            String str = packet1.getTextBodyAsStr();
            System.out.println("收到消息：" + str);
        }
    }

    /**
     * 此方法如果返回null，框架层面则不会发心跳；如果返回非null，框架层面会定时发本方法返回的消息包
     */
    @Override
    public Packet heartbeatPacket(ChannelContext channelContext) {
        String s = JsonKit.toJSONString(new BeatHeartMessage());
        return new IOPacket(new JsonSimplePacket(new JsonObjTextBody()));
    }
}
