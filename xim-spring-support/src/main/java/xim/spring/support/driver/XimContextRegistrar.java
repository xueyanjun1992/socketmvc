package xim.spring.support.driver;

import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.beans.factory.support.GenericBeanDefinition;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.ResourceLoaderAware;
import org.springframework.context.annotation.AnnotationBeanNameGenerator;
import org.springframework.context.annotation.ImportBeanDefinitionRegistrar;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.core.io.ResourceLoader;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.lang.NonNull;
import xim.core.ImServer;
import xim.core.processor.annotation.ImProcessor;
import xim.spring.support.XIMSpringConfig;
import xim.spring.support.annotation.EnableXIM;
import xim.spring.support.context.ImServerContextSpringWrapper;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

public class XimContextRegistrar implements ImportBeanDefinitionRegistrar, ResourceLoaderAware, ApplicationListener<ContextRefreshedEvent> {
    private ResourceLoader resourceLoader;

    @Override
    public void setResourceLoader(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    static Set<BeanDefinitionHolder> beanDefinitionHolders;

    static XIMSpringConfig ximSpringConfig;

    static Set<String> scans;

    @SuppressWarnings("unchecked")
    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, @NonNull BeanDefinitionRegistry beanDefinitionRegistry) {
        Map<String, Object> map = importingClassMetadata.getAnnotationAttributes(EnableXIM.class.getName());
        AnnotationAttributes annoAttrs = AnnotationAttributes.fromMap(map);
        if (annoAttrs == null){
            return;
        }
        String[] processorScans = annoAttrs.getStringArray("processorScan");
        Class< ? extends XIMSpringConfig> configClass = annoAttrs.getClass("config");

        try {
            ximSpringConfig = configClass.getDeclaredConstructor().newInstance();
        } catch (InstantiationException | IllegalAccessException | InvocationTargetException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }

        // 注册配置类
        GenericBeanDefinition ximConfigBeanDefinition = new GenericBeanDefinition();
        ximConfigBeanDefinition.setBeanClass(XimSpringSupportConfig.class);
        ximConfigBeanDefinition.setLazyInit(true);
        beanDefinitionRegistry.registerBeanDefinition(XimSpringSupportConfig.class.getName(),ximConfigBeanDefinition);

        // 注册启动类
        GenericBeanDefinition ximContextRegistrarBeanDefinition = new GenericBeanDefinition();
        ximContextRegistrarBeanDefinition.setBeanClass(XimContextRegistrar.class);
        ximContextRegistrarBeanDefinition.setLazyInit(true);
        beanDefinitionRegistry.registerBeanDefinition(XimContextRegistrar.class.getName(),ximContextRegistrarBeanDefinition);

        // 注册spring包装的im服务上下文类
        GenericBeanDefinition serverContextSpringWrapperDefinition = new GenericBeanDefinition();
        serverContextSpringWrapperDefinition.setBeanClass(ImServerContextSpringWrapper.class);
        serverContextSpringWrapperDefinition.setLazyInit(false);
        beanDefinitionRegistry.registerBeanDefinition(ImServerContextSpringWrapper.class.getName(),serverContextSpringWrapperDefinition);

        scans = new HashSet<>(processorScans.length + 1);
        scans.add("xim.core.processor");
        scans.addAll(Arrays.asList(processorScans));


        XimProcessorBeanDefinitionScanner scanner = new XimProcessorBeanDefinitionScanner(beanDefinitionRegistry);
        scanner.addIncludeFilter(new AnnotationTypeFilter(ImProcessor.class));
        scanner.setBeanNameGenerator(new AnnotationBeanNameGenerator());
        scanner.scan(scans.toArray(new String[0]));

        beanDefinitionHolders = scanner.getBeanDefinitionHolders();
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent contextRefreshedEvent) {

        ApplicationContext applicationContext = contextRefreshedEvent.getApplicationContext();
        XimSpringSupportConfig config = applicationContext.getBean(XimSpringSupportConfig.class);

        if (ximSpringConfig != null){
            config.setXimSpringConfig(ximSpringConfig);
        }

        config.setProcessorScanPackage(scans);
        if (beanDefinitionHolders != null){
            List<Class<?>> processorClasses = new ArrayList<>(beanDefinitionHolders.size());
            for (BeanDefinitionHolder beanDefinitionHolder : beanDefinitionHolders) {
                String beanClassName = beanDefinitionHolder.getBeanDefinition().getBeanClassName();
                Class<?> aClass;
                try {
                    aClass = Class.forName(beanClassName, false, this.getClass().getClassLoader());
                    processorClasses.add(aClass);
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
            config.setProcessorClasses(processorClasses);
        }

        try {
            ImServer imServer = new ImServer(config);
            imServer.start();

            ImServerContextSpringWrapper serverContextSpringWrapper = applicationContext.getBean(ImServerContextSpringWrapper.class);
            serverContextSpringWrapper.setTarget(imServer.getServerContext());
        } catch (Exception e) {
            throw new RuntimeException("xim start fail ===>",e);
        }
    }


}
