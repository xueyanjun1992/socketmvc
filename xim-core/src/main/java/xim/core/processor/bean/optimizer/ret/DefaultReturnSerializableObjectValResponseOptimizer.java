package xim.core.processor.bean.optimizer.ret;

import com.alibaba.fastjson.JSONObject;
import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.processor.bean.ProcessorMethodReturn;

public class DefaultReturnSerializableObjectValResponseOptimizer extends ProcessorMethodReturn.ValOptimizer{

    private final String returnName;
    public DefaultReturnSerializableObjectValResponseOptimizer(String returnName) {
        this.returnName = returnName;
    }

    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);

        JSONObject body = new JSONObject();
        body.put(returnName,returnVal);
        textBody.setBody(body);
        return new JsonSimplePacket(textBody);
    }
}
