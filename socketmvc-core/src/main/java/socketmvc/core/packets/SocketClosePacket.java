package socketmvc.core.packets;

import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.basic.impl.JsonSimplePacket;

import java.util.HashMap;
import java.util.Map;

public class SocketClosePacket extends JsonSimplePacket {

    public SocketClosePacket(){
        this.textBody = new JsonObjTextBody();
        this.setCommand("/@socket-close");
    }

    public SocketClosePacket(Integer code,String reason){
        Map<String, Object> body = new HashMap<>();
        body.put("code",code);
        body.put("reason",reason);
        this.textBody = new JsonObjTextBody();
        this.textBody.setBody(body);
        this.setCommand("/@socket-close");
    }
}
