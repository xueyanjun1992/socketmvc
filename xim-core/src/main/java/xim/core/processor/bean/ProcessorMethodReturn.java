package xim.core.processor.bean;

import com.alibaba.fastjson.JSONObject;
import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.util.ClassUtils;
import xim.core.util.JsonKit;
import xim.core.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;

public class ProcessorMethodReturn {

    private String returnName;

    private Type returnType;

    private Class<?> returnClass;

    private ValOptimizer optimizer;

    public ProcessorMethodReturn(String returnName, Type returnType,Class<?> returnClass) {
        this.returnName = returnName;
        this.returnType = returnType;
        this.returnClass = returnClass;
        this.optimizer = getValOptimizer(this);
    }

    public static ValOptimizer getValOptimizer(ProcessorMethodReturn methodReturn) {
        String returnName = methodReturn.getReturnName();
        Type returnType = methodReturn.getReturnType();
        Class<?> returnClass = methodReturn.getReturnClass();

        if (returnClass.isPrimitive() && returnClass.getName().equals("void")){
            return null;
        }

        ValOptimizer optimizer;
        if (ClassUtils.classAssignableFrom(returnClass, IPacket.class)) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    IPacket returnPacket = (IPacket) returnVal;
                    returnPacket.setEcho(packet.getEcho());
                    return returnPacket;
                }
            };
        } else if (returnClass.equals(ImFile.class) ) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getEcho();
                    JsonObjTextBody textBody = new JsonObjTextBody();
                    textBody.setEcho(callback);
                    try {
                        return new JsonBinPacket(textBody, (ImFile)returnVal);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return null;
                }
            };
        } else if (returnClass.equals(File.class)) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getEcho();
                    JsonObjTextBody textBody = new JsonObjTextBody();
                    textBody.setEcho(callback);
                    try {
                        ImFile imFile = new ImFile((File) returnVal);
                        return new JsonBinPacket(textBody , imFile);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } else if (returnClass.equals(ImMultiFile.class)) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getEcho();
                    JsonObjTextBody textBody = new JsonObjTextBody();
                    textBody.setEcho(callback);
                    try {
                        return new JsonBinPacket(textBody, (ImMultiFile)returnVal);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } else {

            if (returnClass.equals(String.class)
                    || ClassUtils.classAssignableFrom(returnClass, Number.class)
                    || returnClass.isPrimitive()) {

                if (StringUtils.isEmpty(returnName)){
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getEcho();
                            JsonObjTextBody textBody = new JsonObjTextBody();
                            textBody.setEcho(callback);
                            textBody.setBody(returnVal);
                            return new JsonSimplePacket(textBody);
                        }
                    };
                }else {
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getEcho();
                            JsonObjTextBody textBody = new JsonObjTextBody();
                            textBody.setEcho(callback);

                            JSONObject body = new JSONObject();
                            body.put(returnName,returnVal);
                            textBody.setBody(body);
                            return new JsonSimplePacket(textBody);
                        }
                    };
                }

            } else {


                if (StringUtils.isEmpty(returnName)) {
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getEcho();
                            JsonObjTextBody textBody = new JsonObjTextBody();
                            textBody.setEcho(callback);
                            textBody.setBody(returnVal);
                            return new JsonSimplePacket(textBody);
                        }
                    };


                } else {
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getEcho();
                            JsonObjTextBody textBody = new JsonObjTextBody();
                            textBody.setEcho(callback);

                            JSONObject body = new JSONObject();
                            body.put(returnName,returnVal);
                            textBody.setBody(body);
                            return new JsonSimplePacket(textBody);
                        }
                    };

                }
            }

        }
        return optimizer;
    }

    public String getReturnName() {
        return returnName;
    }

    public void setReturnName(String returnName) {
        this.returnName = returnName;
    }

    public Type getReturnType() {
        return returnType;
    }

    public void setReturnType(Type returnType) {
        this.returnType = returnType;
    }

    public Class<?> getReturnClass() {
        return returnClass;
    }

    public void setReturnClass(Class<?> returnClass) {
        this.returnClass = returnClass;
    }

    public ValOptimizer getOptimizer() {
        return optimizer;
    }

    public void setOptimizer(ValOptimizer optimizer) {
        this.optimizer = optimizer;
    }

    public static abstract class ValOptimizer{
        public abstract IPacket value(IContext context, IPacket packet,Object returnVal);
    }
}
