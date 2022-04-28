package xim.core.packets.basic.impl;

import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.basic.Protocol;
import xim.core.util.BytesUtils;

public class JsonHexPacket extends JsonBasicPacket {

    public JsonHexPacket(JsonObjTextBody textBody, String hexBinBody){
        this.textBody = textBody;
        this.binBody = BytesUtils.hexStringToBytes(hexBinBody);
    }

    @Override
    public byte protocolVersion() {
        return Protocol.JSON_TEXT_HEX_CONTENT.getVersion();
    }

    @Override
    public String protocolName() {
        return Protocol.JSON_TEXT_HEX_CONTENT.getName();
    }

}
