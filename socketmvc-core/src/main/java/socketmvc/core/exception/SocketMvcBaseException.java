package socketmvc.core.exception;

/**
 * XIM 基础异常类
 * 所有的xim内抛出的异常都继承自该类
 */
public class SocketMvcBaseException extends RuntimeException{
    public SocketMvcBaseException() {
    }

    public SocketMvcBaseException(String message) {
        super(message);
    }

    public SocketMvcBaseException(String message, Throwable cause) {
        super(message, cause);
    }

    public SocketMvcBaseException(Throwable cause) {
        super(cause);
    }

    public SocketMvcBaseException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
