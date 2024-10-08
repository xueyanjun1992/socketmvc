package socketmvc.core.exception;

/**
 * 无法获取字段异常
 * @author xueyanjun
 */
public class CouldNotGetFieldException extends SocketMvcBaseException {
    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public CouldNotGetFieldException() {
    }

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public CouldNotGetFieldException(String message) {
        super(message);
    }
}
