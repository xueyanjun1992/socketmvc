package xim.core.packets.biz;

import xim.core.packets.ImPacketStaticFactory;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.JsonBasicPacket;

public class BeatHeartMessage implements IMessage<Byte> {

    private Byte content;
    private final String id;

    public BeatHeartMessage() {
        this.id = String.valueOf(System.currentTimeMillis());
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public Integer getType() {
        return 0;
    }


    @Override
    public Long getCreateTime() {
        return null;
    }

    @Override
    public Byte getContent() {
        return content;
    }

    @Override
    public IPacket toPacket(String cmd) {
        JsonBasicPacket packet = ImPacketStaticFactory.createSimplePacket(this);
        packet.setCommand(cmd);
        return packet;
    }

    public void setContent(Byte content) {
        this.content = content;
    }
}
