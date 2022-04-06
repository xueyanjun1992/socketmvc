package xim.core.packets.biz;

import com.alibaba.fastjson.JSONObject;

public class ChatBody extends TextMessage {

    private static final long serialVersionUID = 5731474214655476286L;

    /**
     * 发送用户id;
     */
    private String from;
    /**
     * 目标用户id;
     */
    private String to;
    /**
     * 消息类型;(如：0:text、1:image、2:voice、3:video、4:music、5:news)
     */
    private Integer msgType;
    /**
     * 聊天类型;(1.私聊、2.公聊)
     */
    private Integer chatType;
//    /**
//     * 消息发到哪个群组;
//     * 可一次性设置发送给多个群组
//     * 该字段只有 chatType ==2 的时候起作用
//     */
//    private Set<String> groupId;

    /**
     * 消息发到哪个群组;
     * 可一次性设置发送给多个群组
     * 该字段只有 chatType ==2 的时候起作用
     */
    private String groupId;

    /**
     * 附加字段，该字段主要是客户端用来传递一些自定义参数
     * 例如将用户的昵称传递到该字段中
     */
    private JSONObject extras;

    private ChatBody(){}

    private ChatBody(String msgId ,
                     String from ,
                     String to ,
                     Integer msgType ,
                     Integer chatType ,
                     String content ,
                     String groupId ,
                     Integer cmd ,
                     Long createTime ,
                     JSONObject extras){
        this.msgId = msgId;
        this.from = from ;
        this.to = to;
        this.msgType = msgType;
        this.chatType = chatType;
        this.msgContext = content;
        this.groupId = groupId;
        this.cmd = cmd;
        this.createTime = createTime;
        this.extras = extras;
    }

    public static ChatBody.Builder newBuilder(){
        return new ChatBody.Builder();
    }

    public String getFrom() {
        return from;
    }

    public ChatBody setFrom(String from) {
        this.from = from;
        return this;
    }
    public String getTo() {
        return to;
    }

    public ChatBody setTo(String to) {
        this.to = to;
        return this;
    }

    public Integer getMsgType() {
        return msgType;
    }

    public ChatBody setMsgType(Integer msgType) {
        this.msgType = msgType;
        return this;
    }
    public ChatBody setContent(String content) {
        this.msgContext = content;
        return this;
    }
    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public Integer getChatType() {
        return chatType;
    }

    public ChatType getChatTypeEnum(){
        return ChatType.forNumber(chatType);
    }

    public ChatBody setChatType(Integer chatType) {
        this.chatType = chatType;
        return this;
    }

    public JSONObject getExtras() {
        return extras;
    }

    public ChatBody setExtras(JSONObject extras) {
        this.extras = extras;
        return this;
    }

    public static class Builder extends IMessage.Builder<ChatBody,ChatBody.Builder>{
        /**
         * 来自user_id;
         */
        private String from;
        /**
         * 目标user_id;
         */
        private String to;
        /**
         * 消息类型;(如：0:text、1:image、2:voice、3:video、4:music、5:news)
         */
        private Integer msgType;
        /**
         * 聊天类型;(如公聊、私聊)
         */
        private Integer chatType;
        /**
         * 消息内容;
         */
        private String content;
        /**
         * 消息发到哪个群组;
         */
        private String groupId;

        public Builder(){};

        public Builder from(String from) {
            this.from = from;
            return this;
        }
        public Builder to(String to) {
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
        public Builder content(String content) {
            this.content = content;
            return this;
        }
        public Builder groupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        @Override
        protected Builder getThis() {
            return this;
        }

        @Override
        public ChatBody build(){
            return new ChatBody(
                    this.id ,
                    this.from ,
                    this.to ,
                    this.msgType ,
                    this.chatType ,
                    this.content ,
                    this.groupId ,
                    this.cmd ,
                    this.createTime ,
                    this.extras);
        }
    }
}
