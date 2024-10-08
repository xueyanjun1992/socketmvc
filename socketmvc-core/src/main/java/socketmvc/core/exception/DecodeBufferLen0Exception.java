package socketmvc.core.exception;

/**
 * 解码缓冲区长度不足异常
 * @author xueyanjun
 */
public class DecodeBufferLen0Exception extends SocketMvcBaseException {
    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public DecodeBufferLen0Exception() {
        this("解码异常，bytebuffer.length 小于0");
    }

    /**
     * Constructs a new runtime exception with the specified detail message.
     * The cause is not initialized, and may subsequently be initialized by a
     * call to {@link #initCause}.
     *
     * @param message the detail message. The detail message is saved for
     *                later retrieval by the {@link #getMessage()} method.
     */
    public DecodeBufferLen0Exception(String message) {
        super(message);
    }
}
