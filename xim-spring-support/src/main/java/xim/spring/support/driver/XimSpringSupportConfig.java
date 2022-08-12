package xim.spring.support.driver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import xim.core.codec.IPacketCodec;
import xim.core.config.DefaultXimConfig;
import xim.core.filter.IFilter;
import xim.core.processor.ProcessorMethodHandler;
import xim.core.processor.annotation.ImProcessor;
import xim.core.processor.bean.Processor;
import xim.spring.support.XIMSpringConfig;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;

@Configuration
public class XimSpringSupportConfig extends DefaultXimConfig {

    @Autowired
    private SpringXimProcessorHandler processorHandler;

    private Collection<XIMSpringConfig> ximSpringConfigs;

    private Set<String> processorScanPackage;

    private List<Class<?>> processorClasses;

    public void setXimSpringConfig(Collection<XIMSpringConfig> ximSpringConfigs) {
        this.ximSpringConfigs = ximSpringConfigs;
    }

    @Override
    public List<XIMSpringConfig> getIpConfigs() {
        return List.copyOf(ximSpringConfigs);
    }

    @Override
    public Collection<IFilter> getFilters() {
        Collection<IFilter> filters = new ArrayList<>();
        for (XIMSpringConfig ximSpringConfig : ximSpringConfigs) {
            Collection<IFilter> fls = ximSpringConfig.getFilters();
            if (fls != null){
                filters.addAll(fls);
            }
        }
        return filters;
    }

    @Override
    public Collection<IPacketCodec> getPacketCodecs() {
        Collection<IPacketCodec> packetCodecs = new ArrayList<>();
        for (XIMSpringConfig ximSpringConfig : ximSpringConfigs) {
            Collection<IPacketCodec> pcs = ximSpringConfig.getPacketCodecs();
            if (pcs != null){
                packetCodecs.addAll(pcs);
            }
        }
        return packetCodecs;
    }

    @Override
    public Set<String> getProcessorScanPackage() {
        return processorScanPackage;
    }

    public void setProcessorScanPackage(Set<String> processorScanPackage) {
        this.processorScanPackage = processorScanPackage;
    }

    public List<Class<?>> getProcessorClasses() {
        return processorClasses;
    }

    public void setProcessorClasses(List<Class<?>> processorClasses) {
        this.processorClasses = processorClasses;
    }

    @Override
    public ProcessorMethodHandler getProcessorMethodHandler() {
        if (processorClasses != null){
            processorHandler.setProcessorClasses(processorClasses);
        }
        return processorHandler;
    }

    @Component
    static class SpringXimProcessorHandler extends ProcessorMethodHandler{

        private List<Class<?>> processorClasses;
        @Autowired
        private AutowireCapableBeanFactory beanFactory;


        public void setProcessorClasses(List<Class<?>> processorClasses) {
            this.processorClasses = processorClasses;
        }
        protected List<Class<?>> scanProcessorClass(Collection<String> packages) {
            return processorClasses;
        }

        @Override
        protected <T> Processor<T> createProcessor(Class<T> cls) throws Exception {

            T instance = beanFactory.getBean(cls);
            /*
             * 不自动注入：AUTOWIRE_NO
             * 使用BeanName策略注入：AUTOWIRE_BY_NAME
             * 使用类型装配策略：AUTOWIRE_BY_TYPE
             * 使用构造器装配策略：AUTOWIRE_CONSTRUCTOR
             * 自动装配策略：AUTOWIRE_AUTODETECT
             */
            //beanFactory.autowireBeanProperties(instance, AutowireCapableBeanFactory.AUTOWIRE_BY_TYPE, false);
            //beanFactory.initializeBean(instance, cls.getName() + AutowireCapableBeanFactory.ORIGINAL_INSTANCE_SUFFIX);
            ImProcessor processorAnnotation = cls.getAnnotation(ImProcessor.class);
            Processor<T> processor = new Processor<>(cls.getName(),cls,instance);
            if (processorAnnotation != null) {
                String cmd = processorAnnotation.value();
                processor.setCommand(cmd);
            }
            return processor;
        }
    }

}
