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
import xim.spring.support.context.ImContextSpringWrapper;
import xim.spring.support.context.ImServerContextSpringWrapper;
import java.util.*;

public class XimContextRegistrar implements ImportBeanDefinitionRegistrar, ResourceLoaderAware, ApplicationListener<ContextRefreshedEvent> {
    private ResourceLoader resourceLoader;

    @Override
    public void setResourceLoader(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    static Set<BeanDefinitionHolder> beanDefinitionHolders;

    static Collection<XIMSpringConfig> ximSpringConfigs;

    static Set<String> scans;

    @Override
    public void registerBeanDefinitions(AnnotationMetadata importingClassMetadata, @NonNull BeanDefinitionRegistry beanDefinitionRegistry) {
        Map<String, Object> map = importingClassMetadata.getAnnotationAttributes(EnableXIM.class.getName());
        AnnotationAttributes annoAttrs = AnnotationAttributes.fromMap(map);
        if (annoAttrs == null){
            return;
        }
        // 注册配置类
        registerXIMConfig(beanDefinitionRegistry,annoAttrs);
        // 注册xim上下文相关的类
        registerXIMContext(beanDefinitionRegistry,annoAttrs);
        // 注册启动类
        registerXIMBoot(beanDefinitionRegistry,annoAttrs);
        // 注册xim处理器类
        registerXIMProcessors(beanDefinitionRegistry,annoAttrs);
    }

    /**
     * 注册 XIM 配置
     * @param beanDefinitionRegistry bean定义注册表
     * @param attributes 注解对象
     */
    protected void registerXIMConfig(BeanDefinitionRegistry beanDefinitionRegistry, AnnotationAttributes attributes){
        Class<?>[] configs =  attributes.getClassArray("configs");
        for (Class<?> config : configs) {
            //@EnableXIM 注解配置上的XIMSpringConfig类
            GenericBeanDefinition ximSpringConfigBeanDefinition = new GenericBeanDefinition();
            ximSpringConfigBeanDefinition.setBeanClass(config);
            ximSpringConfigBeanDefinition.setLazyInit(true);
            beanDefinitionRegistry.registerBeanDefinition(config.getName(),ximSpringConfigBeanDefinition);
        }
        //内置的xim spring配置支持类（与@EnableXIM注解上的配置类联合使用加载最终的配置）
        GenericBeanDefinition ximConfigBeanDefinition = new GenericBeanDefinition();
        ximConfigBeanDefinition.setBeanClass(XimSpringSupportConfig.class);
        ximConfigBeanDefinition.setLazyInit(true);
        beanDefinitionRegistry.registerBeanDefinition(XimSpringSupportConfig.class.getName(),ximConfigBeanDefinition);
    }

    /**
     * 注册 XIM 上下文
     * @param beanDefinitionRegistry bean定义注册表
     * @param attributes 注解对象
     */
    protected void registerXIMContext(BeanDefinitionRegistry beanDefinitionRegistry, AnnotationAttributes attributes){
        // 注册spring包装的im服务上下文类
        GenericBeanDefinition serverContextSpringWrapperDefinition = new GenericBeanDefinition();
        serverContextSpringWrapperDefinition.setBeanClass(ImServerContextSpringWrapper.class);
        serverContextSpringWrapperDefinition.setLazyInit(false);
        beanDefinitionRegistry.registerBeanDefinition(ImServerContextSpringWrapper.class.getName(),serverContextSpringWrapperDefinition);

        GenericBeanDefinition imContextSpringWrapperDefinition = new GenericBeanDefinition();
        imContextSpringWrapperDefinition.setBeanClass(ImContextSpringWrapper.class);
        imContextSpringWrapperDefinition.setLazyInit(false);
        beanDefinitionRegistry.registerBeanDefinition(ImContextSpringWrapper.class.getName(),imContextSpringWrapperDefinition);
    }

    /**
     * 注册 XIM 引导（通过该配置自动启动xim server）
     * @param beanDefinitionRegistry bean定义注册表
     * @param attributes 注解对象
     */
    protected void registerXIMBoot(BeanDefinitionRegistry beanDefinitionRegistry, AnnotationAttributes attributes){
        GenericBeanDefinition ximContextRegistrarBeanDefinition = new GenericBeanDefinition();
        ximContextRegistrarBeanDefinition.setBeanClass(XimContextRegistrar.class);
        ximContextRegistrarBeanDefinition.setLazyInit(true);
        beanDefinitionRegistry.registerBeanDefinition(XimContextRegistrar.class.getName(),ximContextRegistrarBeanDefinition);
    }


    /**
     * 注册 XIM 处理器
     * @param beanDefinitionRegistry bean定义注册表
     * @param attributes 注解对象
     */
    protected void registerXIMProcessors(BeanDefinitionRegistry beanDefinitionRegistry, AnnotationAttributes attributes){
        String[] processorScans = attributes.getStringArray("processorScan");
        // 注册扫描路径
        scans = new LinkedHashSet<>(processorScans.length + 1);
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
        //applicationContext.getAutowireCapableBeanFactory().autowireBean();
        if (ximSpringConfigs == null){
            Map<String, XIMSpringConfig> ximSpringConfigMap = applicationContext.getBeansOfType(XIMSpringConfig.class);
            ximSpringConfigs = ximSpringConfigMap.values();
        }
        config.setXimSpringConfig(ximSpringConfigs);
        config.setProcessorScanPackage(scans);

        // 从spring的扫描结果中获取到扫描到的class传递给 ximConfig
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
