package socketmvc.core.processor.bean.optimizer.ret;

import com.alibaba.fastjson.JSONObject;
import socketmvc.core.context.IContext;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.basic.impl.JsonSimplePacket;
import socketmvc.core.processor.bean.ProcessorMethodReturn;

public class DefRetSerializableObjectValResponseOptimizer extends ProcessorMethodReturn.ValOptimizer {

    private final String returnName;
    public DefRetSerializableObjectValResponseOptimizer(String returnName) {
        this.returnName = returnName;
    }

    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getResponseKey();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setResponseKey(callback);
        textBody.setResponse(true);

        JSONObject body = new JSONObject();
        body.put(returnName,returnVal);
        textBody.setBody(body);
        return new JsonSimplePacket(textBody);
    }
}
