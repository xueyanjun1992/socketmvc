package socketmvc.core.exception;

/**
 * 处理器存在模糊方法命令异常
 * @author xueyanjun
 */
public class AmbiguousProcessorMethodCommandException extends SocketMvcBaseException {
    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public AmbiguousProcessorMethodCommandException() {
    }

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public AmbiguousProcessorMethodCommandException(String message) {
        super(message);
    }
}
