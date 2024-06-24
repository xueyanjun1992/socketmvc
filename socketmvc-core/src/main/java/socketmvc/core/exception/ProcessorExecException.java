package socketmvc.core.exception;

/**
 * 处理器执行异常
 * @author xueyanjun
 */
public class ProcessorExecException extends UnknownException {
    public ProcessorExecException() {
    }

    public ProcessorExecException(String message) {
        super(message);
    }

    public ProcessorExecException(String message, Throwable cause) {
        super(message, cause);
    }

    public ProcessorExecException(Throwable cause) {
        super(cause);
    }
}
