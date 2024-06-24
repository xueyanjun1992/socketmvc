package socketmvc.core.exception;

public class SocketNotConnectedException extends RuntimeException{


    public SocketNotConnectedException() {
    }


    public SocketNotConnectedException(String message) {
        super(message);
    }
}
