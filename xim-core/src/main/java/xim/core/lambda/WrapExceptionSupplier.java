package xim.core.lambda;

import xim.core.exception.ImFileIOException;
import xim.core.exception.UnknownException;
import xim.core.exception.XIMBaseException;
import java.io.IOException;

@FunctionalInterface
public interface WrapExceptionSupplier<T> {

    T get() throws Exception;

    static <T> T handleAsCheckedException(WrapExceptionSupplier<T> supplier){
        try {
            return supplier.get();
        }catch (XIMBaseException e) {
            throw e;
        }catch (IOException e){
            throw new ImFileIOException(e);
        }catch (Exception e){
            throw new UnknownException(e);
        }
    }
}
