package xim.spring.utlis;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.beans.factory.config.SmartInstantiationAwareBeanPostProcessor;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.core.annotation.Order;
import org.springframework.lang.NonNull;
import org.springframework.util.Assert;

@Order(0)
public class SpringApplicationContext implements ApplicationContextAware, SmartInstantiationAwareBeanPostProcessor {

    private static ApplicationContext context;

    @Override
    public void setApplicationContext(@NonNull ApplicationContext applicationContext) throws BeansException {
        if (context == null){
            context = applicationContext;
        }
    }

    public static <B> B getBean(String beanName,Class<B> bClass){
        Assert.notNull(context,"工具类中的spring容器上下文对象为空，无法获取bean");
        return context.getBean(beanName,bClass);
    }
    public static Object getBean(String beanName){
        Assert.notNull(context,"工具类中的spring容器上下文对象为空，无法获取bean");
        return context.getBean(beanName);
    }
    public static  <B> B  getBean(Class<B> bClass){
        Assert.notNull(context,"工具类中的spring容器上下文对象为空，无法获取bean");
        return context.getBean(bClass);
    }

    public static <B> B autowireBean(B bean){
        Assert.notNull(context,"工具类中的spring容器上下文对象为空，无法创建bean");
        AutowireCapableBeanFactory beanFactory = context.getAutowireCapableBeanFactory();
        beanFactory.autowireBean(bean);
        return bean;
    }

}
