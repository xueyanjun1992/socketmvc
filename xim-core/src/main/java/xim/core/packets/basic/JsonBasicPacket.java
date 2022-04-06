package xim.core.packets.basic;

import xim.core.packets.basic.impl.JsonTextBody;
import xim.core.util.JsonKit;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

public abstract non-sealed class JsonBasicPacket implements IPacket {

    /**
     * 文本内容
     */
    protected String textBody;

    protected JsonTextBody textBodyWithJSON;
    /**
     * 二进制内容
     */
    protected byte[] binBody;

    /**
     * 业务消息指令
     */
    protected String command;

    /**
     * 客户端传递过来的回调函数名称
     */
    protected String clientCallbackName;

    protected JsonBasicPacket(){}



    public void setBinBody(byte[] body) {
        this.binBody = body;
    }

    public void setTextBody(String textBody) {
        this.textBodyWithJSON = null;
        this.textBody = textBody;
    }

    @Override
    public String getTextBodyAsStr() {
        if (textBody == null && textBodyWithJSON != null){
            textBody = textBodyWithJSON.toString();
        }
        return textBody;
    }

    @Override
    public JsonTextBody getTextBodyAsObject() {
        if (textBodyWithJSON == null){
            textBodyWithJSON = JsonKit.toBean(getTextBodyAsStr(),JsonTextBody.class);
        }
        return textBodyWithJSON;
    }

    @Override
    public InputStream getBinBodyAsStream() {
        return new ByteArrayInputStream(getBinBodyAsBytes());
    }

    @Override
    public byte[] getBinBodyAsBytes() {
        return binBody;
    }

    /**
     * 获取包内指定的业务路径
     * @return str
     */
    public String getCommand(){
        if (command != null && !command.isBlank()){
            return command;
        }
        TextBodyObject textBodyAsJSON = this.getTextBodyAsObject();
        if (command == null && textBodyAsJSON != null){
            command = textBodyAsJSON.getString(CMD_KEY);
        }
        return command;
    }

    public void setCommand(String cmd){
        this.command = cmd;
        JsonTextBody textBodyAsJSON = this.getTextBodyAsObject();
        if (textBodyAsJSON == null){
            textBodyAsJSON = new JsonTextBody();
        }
        textBodyAsJSON.put(CMD_KEY,cmd);
    }

    @Override
    public String getClientCallback(){
        if (clientCallbackName != null && !clientCallbackName.isBlank()){
            return clientCallbackName;
        }
        TextBodyObject textBodyAsJSON = this.getTextBodyAsObject();
        if (clientCallbackName == null && textBodyAsJSON != null){
            clientCallbackName = textBodyAsJSON.getString(CLIENT_CALLBACK_KEY);
        }
        return clientCallbackName;
    }
}
