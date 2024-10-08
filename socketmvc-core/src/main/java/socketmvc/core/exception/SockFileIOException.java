package socketmvc.core.exception;

/**
 * ImFile IO异常
 * @author xueyanjun
 */
public class SockFileIOException extends SocketMvcBaseException {

    public SockFileIOException() {
    }

    public SockFileIOException(String message) {
        super(message);
    }

    public SockFileIOException(String message, Throwable cause) {
        super(message, cause);
    }

    public SockFileIOException(Throwable cause) {
        super(cause);
    }
}
