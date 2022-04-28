package xim.core.packets;

import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;

public class SocketClosePacket extends JsonSimplePacket {

    public SocketClosePacket(){
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setCommand("/@socket-close");
        this.textBody = textBody;
    }
}
