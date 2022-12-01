package xim.core.exception;

/**
 * 未知异常
 * @author xueyanjun
 */
public class UnknownException extends XIMBaseException{

    public UnknownException() {
    }

    public UnknownException(String message) {
        super(message);
    }

    public UnknownException(String message, Throwable cause) {
        super(message, cause);
    }

    public UnknownException(Throwable cause) {
        super(cause);
    }

}
