package xim.core.packets;

import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;

public class SocketClosePacket extends JsonSimplePacket {

    public SocketClosePacket(){
        this.textBody = new JsonObjTextBody();
        this.setCommand("/@socket-close");
    }
}
