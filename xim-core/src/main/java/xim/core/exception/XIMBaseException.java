package xim.core.exception;

/**
 * XIM 基础异常类
 * 所有的xim内抛出的异常都继承自该类
 */
public class XIMBaseException extends RuntimeException{
    public XIMBaseException() {
    }

    public XIMBaseException(String message) {
        super(message);
    }

    public XIMBaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public XIMBaseException(Throwable cause) {
        super(cause);
    }

    public XIMBaseException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
