package socketmvc.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by Mr.xue on 2018/1/14.
 * 标注参数接收
 */
@Documented
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface SocketParam {
    String value();
    boolean root() default false;//标识该注解的参数会被整体解析成一个参数,不存在使用参数名称解析
}
