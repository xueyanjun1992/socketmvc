package xim.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by Mr.xue on 2018/1/14.
 * 标注参数接收
 */
@Documented
@Target({ElementType.PARAMETER,ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ImParam {
    String value() default "ImParam@ROOT";
}
