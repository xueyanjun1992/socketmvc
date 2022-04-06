package xim.core.processor.bean;

import xim.core.context.IContext;
import xim.core.packets.basic.IFilePacket;
import xim.core.packets.basic.IMultiFilePacket;
import xim.core.packets.basic.IPacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.util.ClassUtils;

import java.lang.reflect.Type;

/**
 * Created by xueyanjun on 2018/1/17.
 *
 */
public class ProcessorMethodParam {

    private String name;
    private Class<?> clazz;
    private Type type;
    private ValOptimizer<?> optimizer;

    public ProcessorMethodParam(String name, Class<?> clazz,Type type) {
        this.name = name;
        this.clazz = clazz;
        this.type = type;
        this.optimizer = getValOptimizer(this);
    }

    public static ValOptimizer<?> getValOptimizer(ProcessorMethodParam methodParam){

        String paramName = methodParam.getName();
        Type paramType = methodParam.getType();
        Class<?> paramClass = methodParam.getClazz();

        if (ClassUtils.classAssignableFrom(paramClass,IPacket.class)) {
            return new ValOptimizer<IPacket>() {
                @Override
                public IPacket value(IContext context, IPacket packet) {
                    return packet;
                }
            };

        }
        if (ClassUtils.classAssignableFrom(paramClass,IContext.class)) {
            return new ValOptimizer<IContext>() {
                @Override
                public IContext value(IContext context, IPacket packet) {
                    return context;
                }
            };
        }

        // 封装一个ImFile类，用来接受二进制类型
        if (paramClass.equals(ImFile.class)) {
            return new ValOptimizer<ImFile>() {
                @Override
                public ImFile value(IContext context, IPacket packet) {
                    if (packet instanceof IFilePacket){
                        return ((IFilePacket) packet).getFile();
                    }
                    return null;
                }
            };
        }

        if (paramClass.equals(ImMultiFile.class)) {
            return new ValOptimizer<ImMultiFile>() {
                @Override
                public ImMultiFile value(IContext context, IPacket packet) {
                    if (packet instanceof IMultiFilePacket){
                        return ((IMultiFilePacket) packet).getMultiFile();
                    }
                    return null;
                }
            };
        }

        if (paramName == null || paramName.isEmpty() || paramName.equals("ImParam@ROOT")) {
            return new ValOptimizer<>() {
                @Override
                public Object value(IContext context, IPacket packet) {
                    return packet.getTextBodyAsObject().toJavaObject(paramClass);
                }
            };
        }

        ValOptimizer<?> optimizer;
        // 基本数据类型
        if (paramClass.isPrimitive() || paramClass.equals(String.class) || paramClass.isAssignableFrom(Number.class)) {
            String shortName = paramClass.getSimpleName();
            switch (shortName) {
                case "String" -> optimizer = new ValOptimizer<String>() {
                    @Override
                    public String value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getString(paramName);
                    }
                };
                case "int" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getIntValue(paramName);
                    }
                };
                case "Integer" -> optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getInteger(paramName);
                    }
                };
                case "long" -> optimizer  = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getLongValue(paramName);
                    }
                };
                case "Long" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getLong(paramName);
                    }
                };
                case "BigDecimal" -> optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getBigDecimal(paramName);
                    }
                };
                case "double" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getDoubleValue(paramName);
                    }
                };
                case "Double" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getDouble(paramName);
                    }
                };
                case "float" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getFloatValue(paramName);
                    }
                };
                case "Float" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getFloat(paramName);
                    }
                };
                case "short" -> optimizer  = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getShortValue(paramName);
                    }
                };
                case "Short" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getShort(paramName);
                    }
                };
                case "boolean" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getBooleanValue(paramName);
                    }
                };
                case "Boolean" ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getBoolean(paramName);
                    }
                };
                default ->  optimizer = new ValOptimizer<>() {
                    @Override
                    public Object value(IContext context, IPacket packet) {
                        return packet.getTextBodyAsObject().getObject(paramName,paramClass);
                    }
                };
            }
        } else {
            // 非基本数据类型
            optimizer = new ValOptimizer<>() {
                @Override
                public Object value(IContext context, IPacket packet) {
                    return packet.getTextBodyAsObject().getObject(paramName,paramType);
                }
            };
        }

        return optimizer;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Class<?> getClazz() {
        return clazz;
    }

    public void setClazz(Class<?> clazz) {
        this.clazz = clazz;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public ValOptimizer<?> getOptimizer() {
        return optimizer;
    }

    public void setOptimizer(ValOptimizer<?> optimizer) {
        this.optimizer = optimizer;
    }

    public static abstract class ValOptimizer<T>{
        public abstract T value(IContext context, IPacket packet);
    }
}
