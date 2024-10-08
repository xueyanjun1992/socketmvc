package socketmvc.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by  Mr.xue on 2018/1/14.
 * Controller 区别
 */
@Component
@Documented
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface SocketControl {
    String value() default "";
}
