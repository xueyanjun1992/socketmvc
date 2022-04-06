package xim.core.biz;

import com.alibaba.fastjson.JSONObject;
import xim.core.context.ImChannelContext;

public class ImRequest {

    private final ImChannelContext context;

    private final JSONObject data;

    public ImRequest(ImChannelContext context, JSONObject data) {
        this.context = context;
        this.data = data;
    }

    public JSONObject getData() {
        return data;
    }

    public String getCommand() {
        return data.getString("cmd");
    }

    public String getContextType() {
        return context.getType();
    }
}
