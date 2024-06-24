package socketmvc.core.processor.annotation;

import java.lang.annotation.*;

/**
 * Created by M.xue on 2018/1/14.
 * 标注参数响应json
 */
@Documented
@Target({ElementType.TYPE_USE})
@Retention(RetentionPolicy.RUNTIME)
public @interface SocketResponse {
    String returnName();

}
