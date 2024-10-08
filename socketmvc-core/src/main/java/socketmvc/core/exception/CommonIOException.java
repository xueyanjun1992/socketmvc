package socketmvc.core.exception;

import java.io.IOException;

public class CommonIOException  extends SocketMvcBaseException{
    public CommonIOException() {
    }

    public CommonIOException(String message) {
        super(message);
    }

    public CommonIOException(String message, IOException cause) {
        super(message, cause);
    }

    public CommonIOException(IOException cause) {
        super(cause);
    }
}
