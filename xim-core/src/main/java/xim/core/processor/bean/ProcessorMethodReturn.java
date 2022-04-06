package xim.core.processor.bean;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.util.ClassUtils;
import xim.core.util.JsonKit;
import xim.core.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Optional;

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
                    return (IPacket)returnVal;
                }
            };
        } else if (returnClass.equals(ImFile.class) ) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getClientCallback();
                    try {
                        return new JsonBinPacket("{\"@iscb\":true,\"@cbn\":\"%s\"}".formatted(callback), (ImFile)returnVal);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } else if (returnClass.equals(File.class)) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getClientCallback();
                    try {
                        ImFile imFile = new ImFile((File) returnVal);
                        return new JsonBinPacket("{\"@iscb\":true,\"@cbn\":\"%s\"}".formatted(callback), imFile);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } else if (returnClass.equals(ImMultiFile.class)) {
            optimizer = new ValOptimizer() {
                @Override
                public IPacket value(IContext context, IPacket packet, Object returnVal) {
                    String callback = packet.getClientCallback();
                    try {
                        return new JsonBinPacket("{\"@iscb\":true,\"@cbn\":\"%s\"}".formatted(callback), (ImMultiFile)returnVal);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            };
        } else {

            if (returnClass.equals(String.class)
                    || ClassUtils.classAssignableFrom(returnClass, Number.class)
                    || returnClass.isPrimitive()) {
                optimizer = new ValOptimizer() {
                    @Override
                    public IPacket value(IContext context, IPacket packet, Object returnVal) {
                        String retName = Optional.ofNullable(returnName).orElse("ximParam");
                        String callback = packet.getClientCallback();
                        String result = "{\"%s\":\"%s\",\"@iscb\":true,\"@cbn\":\"%s\"}"
                                .formatted(retName, returnVal, callback);
                        return new JsonSimplePacket(result);
                    }
                };
            } else {


                if (StringUtils.isEmpty(returnName)) {
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getClientCallback();
                            String result = JsonKit.toJSONString(returnVal);
                            result = result.substring(0, result.length() - 1)
                                    + ",\"@iscb\":true,\"@cbn\":\"" + callback + "\"}";
                            return new JsonSimplePacket(result);
                        }
                    };


                } else {
                    optimizer = new ValOptimizer() {
                        @Override
                        public IPacket value(IContext context, IPacket packet, Object returnVal) {
                            String callback = packet.getClientCallback();
                            String result = "{\"@iscb\":true,\"@cbn\":\"%s\",\"%s\":%s}"
                                    .formatted(callback, returnName, JsonKit.toJSONString(returnVal));
                            return new JsonSimplePacket(result);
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
