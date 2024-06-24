package socketmvc.spring.support.driver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import socketmvc.core.codec.ProtocolCodecHandler;
import socketmvc.core.filter.FilterHandler;
import socketmvc.server.config.BatchIpSocketMvcConfig;
import socketmvc.spring.support.SocketMvcSpringConfig;
import socketmvc.core.codec.IPacketCodec;
import socketmvc.core.filter.IFilter;
import socketmvc.core.processor.ProcessorMethodHandler;
import socketmvc.core.processor.annotation.SocketControl;
import socketmvc.core.processor.bean.Processor;

import java.util.*;

@Configuration
public class SocketMvcSpringSupportConfig extends BatchIpSocketMvcConfig {

    @Autowired
    private SpringXimProcessorHandler processorHandler;

    private Collection<SocketMvcSpringConfig> socketMvcSpringConfigs;

    private Set<String> processorScanPackage;

    private List<Class<?>> processorClasses;

    public void setSocketMvcSpringConfig(Collection<SocketMvcSpringConfig> socketMvcSpringConfigs) {
        this.socketMvcSpringConfigs = socketMvcSpringConfigs;
    }

    @Override
    public List<SocketMvcSpringConfig> getIpConfigs() {
        return List.copyOf(socketMvcSpringConfigs);
    }

    @Override
    public Collection<IFilter> getFilters() {
        Collection<IFilter> filters = new HashSet<>();
        for (SocketMvcSpringConfig socketMvcSpringConfig : socketMvcSpringConfigs) {
            Collection<IFilter> fls = socketMvcSpringConfig.getFilters();
            if (fls != null){
                filters.addAll(fls);
            }
        }
        return filters;
    }

    @Override
    public Collection<IPacketCodec> getPacketCodecs() {
        Collection<IPacketCodec> packetCodecs = new HashSet<>();
        for (SocketMvcSpringConfig socketMvcSpringConfig : socketMvcSpringConfigs) {
            Collection<IPacketCodec> pcs = socketMvcSpringConfig.getPacketCodecs();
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

    /**
     * 获取报文的协议编解码器
     *
     * @return ProtocolCodecHandler
     */
    @Override
    public ProtocolCodecHandler getProtocolCodecHandler() {
        return new ProtocolCodecHandler();
    }

    /**
     * 获取mvc过滤器
     *
     * @return ProtocolCodecHandler
     */
    @Override
    public FilterHandler getFilterHandler() {
        return new FilterHandler();
    }

    @Component
    static class SpringXimProcessorHandler extends ProcessorMethodHandler{

        private List<Class<?>> processorClasses;
        @Autowired
        private AutowireCapableBeanFactory beanFactory;


        public void setProcessorClasses(List<Class<?>> processorClasses) {
            this.processorClasses = processorClasses;
        }
        @Override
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
            SocketControl processorAnnotation = cls.getAnnotation(SocketControl.class);
            Processor<T> processor = new Processor<>(cls.getName(),cls,instance);
            if (processorAnnotation != null) {
                String cmd = processorAnnotation.value();
                processor.setCommand(cmd);
            }
            return processor;
        }
    }

}
