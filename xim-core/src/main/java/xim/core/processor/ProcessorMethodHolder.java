package xim.core.processor;

import xim.core.processor.annotation.ImCommand;
import xim.core.processor.annotation.ImProcessor;
import xim.core.processor.bean.Processor;
import xim.core.processor.bean.ProcessorMethod;
import xim.core.util.ClassScanUtils;
import java.lang.reflect.Method;
import java.util.*;

public class ProcessorMethodHolder {

    private final Map<String, ProcessorMethod> PROCESSOR_METHOD_MAP = new HashMap<>();

    public void init(Collection<String> packages) throws Exception {
        
        // 扫描获取包下的所有被@ImProcessor注解标注的类
        List<Class<?>> classes = scanProcessorClass(packages);
        for (Class<?> cls: classes) {
            ImProcessor processorAnnotation = cls.getAnnotation(ImProcessor.class);
            String processorRootCmd = processorAnnotation.value();
            Processor<?> processor = createProcessor(cls);
            Method[] methods = cls.getMethods();
            for (Method method : methods){
                ImCommand commandAnnotation = method.getAnnotation(ImCommand.class);
                if (commandAnnotation != null){
                    String processorMethodCmd = commandAnnotation.value();
                    ProcessorMethod processorMethod = createProcessorMethod(processor,method);
                    add(processorRootCmd + processorMethodCmd , processorMethod);
                }
            }
        }

    }

    protected List<Class<?>> scanProcessorClass(Collection<String> packages){
        List<Class<?>> classes = new LinkedList<>();
        for (String aPackage : packages) {
            List<Class<?>> pcs = ClassScanUtils.getClassListByAnnotation(aPackage, ImProcessor.class);
            classes.addAll(pcs);
        }
        return classes;
    }

    protected <T> Processor<T> createProcessor(Class<T> cls) throws Exception {
        return new Processor<>(cls);
    }

    protected ProcessorMethod createProcessorMethod(Processor<?> processor,Method method) throws Exception {
        return new ProcessorMethod(processor,method);
    }




    public void add(String cmd,ProcessorMethod method){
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


    public ProcessorMethod get(String cmd){
        return PROCESSOR_METHOD_MAP.get(cmd);
    }

}
