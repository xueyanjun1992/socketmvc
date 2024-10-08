package socketmvc.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by Administrator on 2018/2/1.
 */
@Component
@Documented
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Depend {
    Class value() default Depend.class;
}
