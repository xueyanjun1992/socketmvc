package xim.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by Mr.xue on 2018/1/14.
 * 请求函数路径区别
 */
@Documented
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ImCommand {
    String value();
}
