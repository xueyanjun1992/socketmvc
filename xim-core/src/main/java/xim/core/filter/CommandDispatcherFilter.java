package xim.core.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xim.core.context.IContext;
import xim.core.exception.ProcessorExecException;
import xim.core.exception.ResponseException;
import xim.core.exception.UnknownException;
import xim.core.exception.XIMBaseException;
import xim.core.packets.basic.IFilePacket;
import xim.core.packets.basic.IMultiFilePacket;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.TextBodyObj;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.processor.bean.ProcessorMethod;
import xim.core.processor.bean.ProcessorMethodParam;
import xim.core.processor.bean.ProcessorMethodReturn;
import xim.core.util.ClassUtils;
import xim.core.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

/**
 * 命令调度程序过滤器
 * 识别命令码对应的处理器函数并调度执行
 * @author xueyanjun
 */
public class CommandDispatcherFilter extends AbstractFilter {

    private final Logger logger = LoggerFactory.getLogger(CommandDispatcherFilter.class);

    @Override
    public void doFilter(IContext context, Object other, IFilterChain filterChain) {

        IPacket packet = context.getPacket();
        ProcessorMethod processorMethod = obtainProcessorMethod(context,packet);

        if (processorMethod != null) {
            logger.debug("Command[ {} ] , 找到Processor[ {} ]",packet.getCommand(), StringUtils.toStringLazy(processorMethod::getName));
            dispatch(context, packet, processorMethod);
        }

        filterChain.doFilter(context, other);
    }

    @Override
    public String path() {
        return "/**";
    }

    @Override
    public short order() {
        return Short.MAX_VALUE;
    }

    /**
     * 获取method
     * @param context 上下文
     * @param packet packet
     * @return method
     */
    protected ProcessorMethod obtainProcessorMethod(IContext context,IPacket packet){
        if (packet == null) {
            throw new IllegalArgumentException("参数异常，未收到客户端报文");
        }
        String command = packet.getCommand();
        if (command == null) {
            throw new IllegalArgumentException("参数异常，报文中必须包含cmd");
        }
        return context.getServerContext().getImConfig().getProcessorMethodHandler().getProcessorMethod(command);
    }

    /**
     * 获取文本内容
     *
     * @param packet 数据包
     * @return 文本内容json
     */
    protected TextBodyObj obtainTextBodyJSON(IPacket packet) {
        return packet.getTextBodyAsObj();
    }

    /**
     * 获取二进制内容
     *
     * @param packet 数据包
     * @return 二进制内容bytes
     */
    protected byte[] obtainBinBodyBytes(IPacket packet) {
        return packet.getBinBodyAsBytes();
    }


    protected ImFile obtainFile(IPacket packet) {
        if (packet instanceof IFilePacket filePacket){
            return filePacket.getFile();
        }
        return null;
    }

    protected ImMultiFile obtainMultiFile(IPacket packet) {
        if (packet instanceof IMultiFilePacket filePacket){
            return filePacket.getMultiFile();
        }
        return null;
    }

    /**
     * 匹配业务处理器并执行
     *
     * @param context         tcp上下文
     * @param packet          数据包
     * @param processorMethod 业务处理器对象
     */
    protected void dispatch(IContext context, IPacket packet, ProcessorMethod processorMethod) {

        List<ProcessorMethodParam> params = processorMethod.getParams();
        Object[] parameters = new Object[params.size()];

        // 解析packet参数传入到method参数中
        for (int i = 0; i < params.size(); i++) {
            ProcessorMethodParam param = params.get(i);
            if (param.getOptimizer() != null){
                parameters[i] = param.getOptimizer().value(context,packet);
            }else {
                parameters[i] = requestParam(context,packet,param);
            }
        }

        ProcessorMethodReturn methodReturn = processorMethod.getReturn();
        try {
            Object result = processorMethod.invoke(parameters);
            if (result != null){
                IPacket imPacket;
                ProcessorMethodReturn.ValOptimizer optimizer = methodReturn.getOptimizer();
                if (optimizer != null){
                    imPacket = optimizer.value(context, packet, result);
                }else {
                    imPacket = responseData(context,packet,processorMethod,result);
                }
                context.send(imPacket);
            }

        }catch (XIMBaseException xe){
            // 响应异常时，直接抛出，避免循环异常
            throw xe;
        }catch (InvocationTargetException ite){
            Throwable ta = ite.getTargetException();
            if (ta instanceof RuntimeException rta){
                throw rta;
            }else {
                throw new ProcessorExecException(ta);
            }
        }catch (Exception e) {
            throw new UnknownException(e);
        }
    }

    @Deprecated
    public Object requestParam(IContext context, IPacket packet,ProcessorMethodParam param){

        TextBodyObj textBodyAsJSON = obtainTextBodyJSON(packet);
        String paramName = param.getName();
        Type paramType = param.getType();
        Class<?> paramClass = param.getClazz();

        if (ClassUtils.classAssignableFrom(paramClass,IPacket.class)) {
            return packet;
        }
        if (ClassUtils.classAssignableFrom(paramClass,IContext.class)) {
            return context;
        }

        // 封装一个ImFile类，用来接受二进制类型
        if (paramClass.equals(ImFile.class)) {
            return obtainFile(packet);
        }

        if (paramClass.equals(ImMultiFile.class)) {
            return obtainMultiFile(packet);
        }

        if (paramName == null || paramName.isEmpty() || paramName.equals("ImParam@ROOT")) {
            return textBodyAsJSON.toJavaObject(paramClass);
        }

        Object parameter = null;
        // 基本数据类型
        if (paramClass.isPrimitive() || paramClass.equals(String.class) || paramClass.isAssignableFrom(Number.class)) {
            String shortName = paramClass.getSimpleName();
            switch (shortName) {
                case "String" -> parameter = textBodyAsJSON.getString(paramName);
                case "int" -> parameter = textBodyAsJSON.getIntValue(paramName);
                case "Integer" -> parameter = textBodyAsJSON.getInteger(paramName);
                case "long" -> parameter = textBodyAsJSON.getLongValue(paramName);
                case "Long" -> parameter = textBodyAsJSON.getLong(paramName);
                case "BigDecimal" -> parameter = textBodyAsJSON.getBigDecimal(paramName);
                case "double" -> parameter = textBodyAsJSON.getDoubleValue(paramName);
                case "Double" -> parameter = textBodyAsJSON.getDouble(paramName);
                case "float" -> parameter = textBodyAsJSON.getFloatValue(paramName);
                case "Float" -> parameter = textBodyAsJSON.getFloat(paramName);
                case "short" -> parameter = textBodyAsJSON.getShortValue(paramName);
                case "Short" -> parameter = textBodyAsJSON.getShort(paramName);
                case "boolean" -> parameter = textBodyAsJSON.getBooleanValue(paramName);
                case "Boolean" -> parameter = textBodyAsJSON.getBoolean(paramName);
                default -> textBodyAsJSON.getObject(paramName, paramClass);
            }
        } else {
            // 非基本数据类型
            parameter = textBodyAsJSON.getObject(paramName, paramType);
        }
        return parameter;
    }



    @Deprecated
    public IPacket responseData(IContext context, IPacket packet,ProcessorMethod processorMethod,Object result) throws IOException {
        ProcessorMethodReturn methodReturn = processorMethod.getReturn();
        String clientCallback = packet.getResponseKey();
            IPacket imPacket = null;
            if (result instanceof IPacket) {
                imPacket = (IPacket) result;
            } else if (result instanceof ImFile imFile) {
                JsonObjTextBody textBody = new JsonObjTextBody();
                textBody.setResponseKey(clientCallback);
                imPacket = new JsonBinPacket(textBody, imFile);
            } else if (result instanceof File file) {
                ImFile imFile = new ImFile(file);
                JsonObjTextBody textBody = new JsonObjTextBody();
                textBody.setResponseKey(clientCallback);
                imPacket = new JsonBinPacket(textBody , imFile);
            } else if (result instanceof ImMultiFile files){
                JsonObjTextBody textBody = new JsonObjTextBody();
                textBody.setResponseKey(clientCallback);
                imPacket = new JsonBinPacket(textBody, files);
            } else {
                String returnName =  Optional.ofNullable(methodReturn.getReturnName()).orElse("ximParam");
                JsonObjTextBody textBody = new JsonObjTextBody();
                textBody.setResponseKey(clientCallback);
                if (result instanceof String || result instanceof Number) {
                    HashMap<Object, Object> ret = new HashMap<>();
                    ret.put(returnName,result);
                    textBody.setBody(ret);
                } else {
                    if (StringUtils.isEmpty(methodReturn.getReturnName())){
                        textBody.setBody(result);
                    }else {
                        HashMap<Object, Object> ret = new HashMap<>();
                        ret.put(returnName,result);
                        textBody.setBody(ret);
                    }
                }
                imPacket = new JsonSimplePacket(textBody);
            }
        return imPacket;
    }


}
