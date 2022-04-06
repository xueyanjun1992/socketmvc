package xim.core.packets;

import xim.core.packets.basic.impl.JsonSimplePacket;

public class SocketClosePacket extends JsonSimplePacket {
    private SocketClosePacket(String textBody) {
        super(textBody);
    }

    public SocketClosePacket(){
        this("{\"%s\":\"/@socket-close\"}".formatted(CMD_KEY));
    }
}
