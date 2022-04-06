package xim.core.packets;

import xim.core.packets.basic.impl.JsonSimplePacket;

public class ErrorPacket extends JsonSimplePacket {

    public ErrorPacket(String err) {
        super(String.format("{\"err\":\"%s\",\"%s\":\"/@error-response\"}",err,CMD_KEY));
    }

    public ErrorPacket(Exception e) {
        this(e.getMessage());
    }

}
