package socketmvc.spring.support.driver;

import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.support.BeanDefinitionRegistry;
import org.springframework.context.annotation.ClassPathBeanDefinitionScanner;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ResourceLoader;

import java.util.Set;

public class SocketMvcProcessorBeanDefinitionScanner extends ClassPathBeanDefinitionScanner {

    protected Set<BeanDefinitionHolder> beanDefinitionHolders;

    public SocketMvcProcessorBeanDefinitionScanner(BeanDefinitionRegistry registry) {
        super(registry);
    }

    public SocketMvcProcessorBeanDefinitionScanner(BeanDefinitionRegistry registry, boolean useDefaultFilters) {
        super(registry, useDefaultFilters);
    }

    public SocketMvcProcessorBeanDefinitionScanner(BeanDefinitionRegistry registry, boolean useDefaultFilters, Environment environment) {
        super(registry, useDefaultFilters, environment);
    }

    public SocketMvcProcessorBeanDefinitionScanner(BeanDefinitionRegistry registry, boolean useDefaultFilters, Environment environment, ResourceLoader resourceLoader) {
        super(registry, useDefaultFilters, environment, resourceLoader);
    }

    @Override
    protected Set<BeanDefinitionHolder> doScan(String... basePackages) {
        beanDefinitionHolders = super.doScan(basePackages);
        return beanDefinitionHolders;
    }

    public Set<BeanDefinitionHolder> getBeanDefinitionHolders() {
        return beanDefinitionHolders;
    }
}
