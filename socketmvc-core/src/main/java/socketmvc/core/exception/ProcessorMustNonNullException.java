package socketmvc.core.exception;

/**
 * 处理器必须非空异常
 * @author xueyanjun
 */
public class ProcessorMustNonNullException extends SocketMvcBaseException {
    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public ProcessorMustNonNullException() {
        this("processor不能创建为null");
    }

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public ProcessorMustNonNullException(String message) {
        super(message);
    }
}
