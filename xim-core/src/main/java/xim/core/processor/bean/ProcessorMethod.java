package xim.core.processor.bean;

import xim.core.processor.annotation.ImResponse;
import xim.core.processor.annotation.ImParam;

import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by Mr.xue on 2018/1/15.
 * 存储请求类与函数信息
 */

public class ProcessorMethod {

    private String name;

    private Processor<?> processor;
    /*函数反射信息*/
    private Method method;
    /*入参信息*/
    private List<ProcessorMethodParam> params;
    /*返回值信息*/
    private ProcessorMethodReturn returnObj;

    public ProcessorMethod(Processor<?> processor, Method method) {
        this(processor,method,getMethodParams(method),getMethodReturn(method));
    }

    public ProcessorMethod(Processor<?> processor, Method method, List<ProcessorMethodParam> params,ProcessorMethodReturn returnObj) {
        this.processor = processor;
        this.method = method;
        this.params = params;
        this.returnObj = returnObj;
        this.name = this.processor.getName() + "#" + this.method.getName();
    }

    private static List<ProcessorMethodParam> getMethodParams(Method method){
        Parameter[] parameters = method.getParameters();
        List<ProcessorMethodParam> params = new ArrayList<>(parameters.length);
        for (Parameter parameter : parameters) {
            ImParam paramAnnotation = parameter.getAnnotation(ImParam.class);
            String paramName = null;
            if (paramAnnotation != null){
                paramName = paramAnnotation.value();
            }
            Type paramType = parameter.getParameterizedType();
            Class<?> paramClazz = parameter.getType();
            params.add(new ProcessorMethodParam(paramName,paramClazz,paramType));

        }
        return params;
    }

    private static ProcessorMethodReturn getMethodReturn(Method method){
        AnnotatedType annotatedReturnType = method.getAnnotatedReturnType();
        ImResponse responseAnnotation = annotatedReturnType.getAnnotation(ImResponse.class);
        String returnName = null;
        if (responseAnnotation!=null){
            returnName = responseAnnotation.returnName();
        }
       return new ProcessorMethodReturn(returnName,annotatedReturnType.getType(),method.getReturnType());
    }

    public Processor<?> getProcessor() {
        return processor;
    }

    public void setProcessor(Processor<?> processor) {
        this.processor = processor;
    }

    public Method getMethod() {
        return method;
    }

    public void setMethod(Method method) {
        this.method = method;
    }

    public List<ProcessorMethodParam> getParams() {
        return params;
    }

    public void setParams(List<ProcessorMethodParam> params) {
        this.params = params;
    }

    public ProcessorMethodReturn getReturn() {
        return returnObj;
    }

    public void setReturn(ProcessorMethodReturn returnObj) {
        this.returnObj = returnObj;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Object invoke(Object... args) throws InvocationTargetException, IllegalAccessException {
       return this.method.invoke(this.processor.getInstance(),args);
    }
}
