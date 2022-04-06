package xim.core.processor;

import xim.core.processor.annotation.ImCommand;
import xim.core.processor.annotation.ImProcessor;
import xim.core.processor.bean.Processor;
import xim.core.processor.bean.ProcessorMethod;
import xim.core.util.ClassScanUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.*;

public class ProcessorMethodHolder {

    private final static Map<String, ProcessorMethod> PROCESSOR_METHOD_MAP = new HashMap<>();

    public static void init(Collection<String> packages) throws InvocationTargetException, NoSuchMethodException, InstantiationException, IllegalAccessException {
        for (String aPackage : packages) {
            // 扫描获取包下的所有被@ImProcessor注解标注的类
            List<Class<?>> classes = ClassScanUtils.getClassListByAnnotation(aPackage, ImProcessor.class);
            for (Class<?> cls: classes) {
                ImProcessor processorAnnotation = cls.getAnnotation(ImProcessor.class);
                String processorRootCmd = processorAnnotation.value();
                Processor<?> processor = new Processor<>(cls);
                Method[] methods = cls.getMethods();
                for (Method method : methods){
                    ImCommand commandAnnotation = method.getAnnotation(ImCommand.class);
                    if (commandAnnotation != null){
                        String processorMethodCmd = commandAnnotation.value();
                        ProcessorMethod processorMethod = new ProcessorMethod(processor,method);
                        add(processorRootCmd + processorMethodCmd , processorMethod);
                    }
                }
            }
        }
    }


    public static void add(String cmd,ProcessorMethod method){
        if (!cmd.startsWith("/@")){
           // 非内置处理器
            ProcessorMethod pre = PROCESSOR_METHOD_MAP.put(cmd, method);
            if (pre != null){
                throw new RuntimeException("存在相同的命令码 ："+cmd);
            }
        }else {
            // 以 /@ 开头的命令码为框架内置的处理器，可以进行覆盖
            PROCESSOR_METHOD_MAP.put(cmd, method);
        }
    }


    public static ProcessorMethod get(String cmd){
        return PROCESSOR_METHOD_MAP.get(cmd);
    }

}
