package xim.core.processor.bean;

import com.alibaba.fastjson.JSONObject;
import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.processor.bean.optimizer.ret.*;
import xim.core.util.ClassUtils;
import xim.core.util.StringUtils;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;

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
            optimizer = new DefaultReturnPacketValOptimizer();
        } else if (returnClass.equals(ImFile.class) ) {
            optimizer = new DefaultReturnImFileValOptimizer();
        } else if (returnClass.equals(File.class)) {
            optimizer = new DefaultReturnFileValOptimizer();
        } else if (returnClass.equals(ImMultiFile.class)) {
            optimizer = new DefaultReturnImMultiFileValOptimizer();
        } else {

            if (returnClass.isArray()){
                Class<?> componentType = returnClass.getComponentType();
                if (componentType.equals(ImFile.class)){
                    optimizer = new DefaultReturnImFileArrayValOptimizer();
                    return optimizer;
                }
                if (componentType.equals(File.class)){
                    optimizer = new DefaultReturnFileArrayValOptimizer();
                    return optimizer;
                }
                if (ClassUtils.classAssignableFrom(componentType, IPacket.class)){
                    optimizer = new NotSupportReturnTypeValOptimizer(returnClass);
                    return optimizer;
                }
            }

            if (ClassUtils.classAssignableFrom(returnClass, Collection.class)){
                ParameterizedType pType =  ((ParameterizedType)returnType);
                Class<?> actualTypeArgument = (Class<?>) pType.getActualTypeArguments()[0];
                if (actualTypeArgument.equals(ImFile.class)){
                    optimizer = new DefaultReturnImFileCollectionValOptimizer();
                    return optimizer;
                }
                if (actualTypeArgument.equals(File.class)){
                    optimizer = new DefaultReturnFileCollectionValOptimizer();
                    return optimizer;
                }
                if (ClassUtils.classAssignableFrom(actualTypeArgument, IPacket.class)){
                    optimizer = new NotSupportReturnTypeValOptimizer(returnType);
                    return optimizer;
                }
            }

            if (StringUtils.isEmpty(returnName)) {
                optimizer = new DefaultReturnSerializableObjectValOptimizer();
            } else {
                optimizer = new DefaultReturnSerializableObjectValResponseOptimizer(returnName);
            }
//            if (returnClass.equals(String.class)
//                    || ClassUtils.classAssignableFrom(returnClass, Number.class)
//                    || returnClass.isPrimitive()) {
//            }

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
