package socketmvc.core.exception;

/**
 * 未知异常
 * @author xueyanjun
 */
public class UnknownException extends SocketMvcBaseException {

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
