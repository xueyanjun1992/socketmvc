package xim.core.packets.biz;

import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.annotation.JSONField;
import xim.core.exception.XIMBaseException;
import xim.core.packets.ImPacketStaticFactory;
import xim.core.packets.basic.IPacket;

import java.io.IOException;

public class ChatBody<P,C> implements IMessage<C> {

    private static final long serialVersionUID = 5731474214655476286L;

    /**
     * 消息唯一id
     */
    private String id;

    /**
     * 消息内容
     */
    private C content;

    /**
     * 消息创建时间
     */
    private Long createTime;
    /**
     * 发送用户id;
     */
    private P from;
    /**
     * 目标用户id;
     */
    private P to;
    /**
     * 消息类型;(如：0:text、1:image、2:voice、3:video、4:music、5:news)
     */
    private Integer msgType;
    /**
     * 聊天类型;(1.私聊、2.公聊)
     */
    private Integer chatType;

    /*
     * 消息发到哪个群组;
     * 可一次性设置发送给多个群组
     * 该字段只有 chatType ==2 的时候起作用
     */
    //private String groupId;

    /**
     * 附加字段，该字段主要是客户端用来传递一些自定义参数
     * 例如将用户的昵称传递到该字段中
     */
    private JSONObject extras;

    public ChatBody(){}

    public ChatBody(String msgId ,
                     P from ,
                     P to ,
                     Integer msgType ,
                     Integer chatType ,
                     C content ,
                     Long createTime ,
                     JSONObject extras){
        this.id = msgId;
        this.from = from ;
        this.to = to;
        this.msgType = msgType;
        this.chatType = chatType;
        this.content = content;
        if (createTime == null){
            createTime = System.currentTimeMillis();
        }
        this.createTime = createTime;
        this.extras = extras;
    }

    public static ChatBody.Builder newBuilder(){
        return new ChatBody.Builder();
    }

    @Override
    public String getId() {
        return this.id;
    }


    public ChatBody<P,C> setId(String id) {
        this.id = id;
        return this;
    }

    @JSONField(serialize = false)
    @Override
    public Integer getType() {
        return this.msgType;
    }
    public ChatBody<P,C> setCreateTime(Long createTime) {
        this.createTime = createTime;
        return this;
    }
    @Override
    public Long getCreateTime() {
        return this.createTime;
    }

    public ChatBody<P,C> setContent(C content) {
        this.content = content;
        return this;
    }
    @Override
    public C getContent() {
        return this.content;
    }

    public P getFrom() {
        return from;
    }

    public ChatBody<P,C> setFrom(P from) {
        this.from = from;
        return this;
    }
    public P getTo() {
        return to;
    }

    public ChatBody<P,C> setTo(P to) {
        this.to = to;
        return this;
    }

    public Integer getMsgType() {
        return msgType;
    }

    public ChatBody<P,C> setMsgType(Integer msgType) {
        this.msgType = msgType;
        return this;
    }

    public Integer getChatType() {
        return chatType;
    }

    public ChatType getChatTypeEnum(){
        return ChatType.forNumber(chatType);
    }

    public ChatBody<P,C> setChatType(Integer chatType) {
        this.chatType = chatType;
        return this;
    }

    public JSONObject getExtras() {
        return extras;
    }

    public ChatBody<P,C> setExtras(JSONObject extras) {
        this.extras = extras;
        return this;
    }

    public IPacket toPacket(){
      return toPacket(null);
    }
    @Override
    public IPacket toPacket(String cmd) {
        Integer type = this.getType();
        IPacket packet;
        if (type == 0 || type == 5 ){
            packet = ImPacketStaticFactory.createSimplePacket(this);
        }else if (type > 0 && type < 5){
            C content = this.getContent();
            ImFile file = (ImFile) content;
            this.setContent(null);
            try {
                packet = ImPacketStaticFactory.createBinPacket(this,file);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }else {
            throw new XIMBaseException(String.format("默认ChatBody中未定义type: %d, 如有必要请重写toPacket方法",type) );
        }
        packet.setCommand(cmd);
        return packet;
    }

    public static class Builder extends IMessage.Builder<ChatBody<?,?>,ChatBody.Builder>{
        /**
         * 来自user_id;
         */
        private Object from;
        /**
         * 目标user_id;
         */
        private Object to;
        /**
         * 消息类型;(如：0:text、1:image、2:voice、3:video、4:music、5:news)
         */
        private Integer msgType;
        /**
         * 聊天类型;(如公聊、私聊)
         */
        private Integer chatType;

        private JSONObject extras;


        public Builder(){};

        public Builder from(Object from) {
            this.from = from;
            return this;
        }
        public Builder to(Object to) {
            this.to = to;
            return this;
        }
        public Builder msgType(Integer msgType) {
            this.msgType = msgType;
            return this;
        }
        public Builder chatType(Integer chatType) {
            this.chatType = chatType;
            return this;
        }

        @Override
        protected Builder getThis() {
            return this;
        }

        @Override
        public ChatBody<?,?> build(){
            return new ChatBody<>(
                    this.id,
                    this.from,
                    this.to,
                    this.msgType,
                    this.chatType,
                    this.content,
                    this.createTime,
                    this.extras);
        }
    }
}
