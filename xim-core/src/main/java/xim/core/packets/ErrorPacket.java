package xim.core.packets;

import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;

public class ErrorPacket extends JsonSimplePacket {

    public ErrorPacket(String err) {
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setCommand("/@error-response");
        textBody.setBody(err);
        this.textBody = textBody;
    }

    public ErrorPacket(Exception e) {
        this(e.getMessage());
    }

}
