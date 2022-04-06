package xim.core.packets.biz;

import com.alibaba.fastjson.annotation.JSONField;

public class BeatHeartMessage implements IMessage<Byte> {

    private Byte content;
    private String id;

    public BeatHeartMessage() {
        this.id = String.valueOf(System.currentTimeMillis());
    }

    @Override
    public String getId() {
        return null;
    }

    @JSONField(name = "@cmd")
    @Override
    public String getCmd() {
        return "/@beat-heart";
    }

    @Override
    public Long getCreateTime() {
        return null;
    }

    @Override
    public Byte getContent() {
        return content;
    }

    public void setContent(Byte content) {
        this.content = content;
    }
}
