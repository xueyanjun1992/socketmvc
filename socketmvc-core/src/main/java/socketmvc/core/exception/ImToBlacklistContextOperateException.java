package socketmvc.core.exception;

/**
 * 黑名单上下文操作异常
 * @author xueyanjun
 */
public class ImToBlacklistContextOperateException extends SocketMvcBaseException {
    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public ImToBlacklistContextOperateException() {
    }

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public ImToBlacklistContextOperateException(String message) {
        super(message);
    }
}
