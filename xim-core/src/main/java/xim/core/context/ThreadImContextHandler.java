package xim.core.context;

public class ThreadImContextHandler {
    private final static  ThreadLocal<ImChannelContext> contextThreadLocal = new ThreadLocal<>();

    public static ImChannelContext get(){
       return contextThreadLocal.get();
    }

    public static void set(ImChannelContext context){
        contextThreadLocal.set(context);
    }

    public static void remove(){
        contextThreadLocal.remove();
    }
}
