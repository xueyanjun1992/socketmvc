package xim.core.packets;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.tio.core.ChannelContext;
import org.tio.http.common.HttpRequest;
import org.tio.http.common.HttpResponse;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.util.JsonKit;

import java.util.HashMap;
import java.util.Map;

public class WsHandshakePacket extends JsonSimplePacket {

    // 握手标识 0代表正在握手，1代表已经握手完成
    private Byte handshakeFlag;
    private final HttpRequest httpRequest;

    public WsHandshakePacket(HttpRequest httpRequest, HttpResponse httpResponse, ChannelContext channelContext) {
        super(new JsonObjTextBody());
        this.textBody.setBody(httpRequest.getHeaders());
        this.httpRequest = httpRequest;
        this.setHandshakeFlag((byte)0);
    }

    public Byte getHandshakeFlag() {
        return handshakeFlag;
    }

    public boolean shakingHands(){
        return handshakeFlag == 0;
    }

    public void setHandshakeFlag(Byte handshakeFlag) {
        if (handshakeFlag < 0 || handshakeFlag > 1){
            throw new IllegalArgumentException("参数异常，handshakeFlag取值只能是 1 或者 0 ;");
        }
        if (handshakeFlag == 0){
            this.setCommand("/@ws-handshake");
        }else {
            this.setCommand("/@ws-handshake-after");
        }
        this.handshakeFlag = handshakeFlag;
    }

    public Map<String,String> getRequestHeaders(){
       return httpRequest.getHeaders();
    }

    public String getRequestHeader(String key){
        return httpRequest.getHeader(key);
    }

    public String getRequestParam(String key){
        return httpRequest.getParam(key);
    }

    @Override
    public String getCommand() {
        return super.getCommand();
    }

    @Override
    public String getResponseKey() {
        return "";
    }
}
