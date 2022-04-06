package xim.core.packets.basic.impl;

import com.alibaba.fastjson.JSONObject;
import xim.core.packets.TypeReference;
import xim.core.packets.basic.TextBodyObject;

import java.io.Serial;
import java.io.Serializable;

public class JsonTextBody extends JSONObject implements TextBodyObject, Serializable {

    @Serial
    private static final long serialVersionUID = -2655453456889L;

    @Override
    public <T> T getObject(String key, TypeReference<T> typeReference) {
        return this.getObject(key,typeReference.getType());
    }

    @Override
    public String toString() {
        return this.toJSONString();
    }
}
