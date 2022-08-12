package xim.spring.support.annotation;

import org.springframework.context.annotation.Import;
import xim.spring.support.XIMSpringConfig;
import xim.spring.support.driver.XimContextRegistrar;
import java.lang.annotation.*;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
@Documented
@Import({XimContextRegistrar.class})
public @interface EnableXIM {

    /**
     * 扫描的包
     */
    String[] processorScan();

    /**
     * 其它配置，例如端口配置，过滤器配置等
     */
    Class< ? extends XIMSpringConfig>[] configs();

}
