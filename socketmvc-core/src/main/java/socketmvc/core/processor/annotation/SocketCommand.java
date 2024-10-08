package socketmvc.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by Mr.xue on 2018/1/14.
 * 请求函数路径区别
 */
@Documented
@Target({ElementType.METHOD,ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface SocketCommand {
    /*命令码的值*/
    String value();
    /*标记该命令码是否是根命令码，是根时路径扫描包时不与@Processor上的值参与路径拼接*/
    boolean root() default false;
}
