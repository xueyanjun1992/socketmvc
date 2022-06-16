package xim.core.exception;

/**
 * 不支持返回类型异常
 * @author xueyanjun
 */
public class NotSupportReturnTypeException extends XIMBaseException{
    public NotSupportReturnTypeException() {
    }

    public NotSupportReturnTypeException(String message) {
        super(message);
    }
}
