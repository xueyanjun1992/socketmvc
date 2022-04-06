package xim.core.packets.biz;

public class TextMessage implements IMessage<String>{

    protected String msgId;

    protected Integer cmd;

    protected Long createTime;

    protected String msgContext;

    @Override
    public String getId() {
        return msgId;
    }

    @Override
    public String getCmd() {
        return cmd.toString();
    }

    @Override
    public Long getCreateTime() {
        return createTime;
    }

    @Override
    public String getContent() {
        return msgContext;
    }
}
