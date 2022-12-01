package xim.core.exception;

/**
 * ImFile IO异常
 * @author xueyanjun
 */
public class ImFileIOException extends XIMBaseException {

    public ImFileIOException() {
    }

    public ImFileIOException(String message) {
        super(message);
    }

    public ImFileIOException(String message, Throwable cause) {
        super(message, cause);
    }

    public ImFileIOException(Throwable cause) {
        super(cause);
    }
}
