package socketmvc.core.packets;

import socketmvc.core.exception.ResponseException;
import socketmvc.core.packets.basic.IPacket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;

/**
 *  响应包Future,可用来等待对端的响应报文包
 * @author xueyanjun
 */
public class ResponseFuture implements Future<IPacket> {

    // 缓存池,当响应包到达,会从缓存池中获取Future并其设置完成
    private static final ConcurrentMap<String,ResponseFuture> FUTURE_POOL = new ConcurrentHashMap<>();

    public static ScheduledFuture<?> checkRemoveScheduled;

    // 所有等待响应包的线程
    private final Set<Thread> threads = new HashSet<>();

    // 所有等待响应包的异步回调函数
    private final Set<Consumer<IPacket> > asyncCalls = new HashSet<>();

    // 响应包
    private volatile IPacket pkt;

    // 响应键
    private String responseKey;

    // 当前future的过期移除时间,毫秒值
    private final long timeoutAt;

    static {
        // 自动删除长时间没有收到回复的响应包Future, 避免内存溢出, 目前是超过三分钟没有响应的就认为是废弃的包
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1);
        checkRemoveScheduled = scheduledThreadPoolExecutor.scheduleWithFixedDelay(() -> {
            long now = System.currentTimeMillis();
            List<ResponseFuture> removes = new ArrayList<>();
            for (ResponseFuture future : FUTURE_POOL.values()) {
                long timeout = future.getTimeoutAt();
                if (now >= timeout) {
                    removes.add(future);
                }
            }
            if (!removes.isEmpty()) {
                for (ResponseFuture future : removes) {
                    future.cancel(true);
                }
            }
        }, 1000, 1000 * 60 * 3, TimeUnit.MILLISECONDS);
    }

    public ResponseFuture(String responseKey) {
        this.responseKey = responseKey;
        this.timeoutAt = System.currentTimeMillis() + 1000 * 60 * 3;
    }

    public void setResponseKey(String responseKey) {
        this.responseKey = responseKey;
    }

    public String getResponseKey() {
        return responseKey;
    }

    public long getTimeoutAt() {
        return timeoutAt;
    }

    @Override
    public boolean cancel(boolean mayInterruptIfRunning) {
        this._notify();
        return true;
    }


    @Override
    public boolean isCancelled() {
        return this.pkt == null && !FUTURE_POOL.containsKey(this.responseKey);
    }


    @Override
    public boolean isDone() {
        return this.pkt != null && !FUTURE_POOL.containsKey(this.responseKey);
    }


    @Override
    public IPacket get() {
        return this.getOrNull();
    }

    @Override
    public IPacket get(long timeout, TimeUnit unit) {
        return this.getOrNull(timeout,unit);
    }

    public IPacket getOrNull(long timeout, TimeUnit unit){
        if (this.pkt == null){
            threads.add(Thread.currentThread());
            LockSupport.parkNanos(unit.toNanos(timeout));
        }
        if (this.pkt instanceof ErrorPacket){
            throw new ResponseException(this.pkt.getTextBodyAsStr());
        }
        return this.pkt;
    }

    public IPacket getOrNull() {
        if (this.pkt == null){
            threads.add(Thread.currentThread());
            LockSupport.park();
        }
        if (this.pkt instanceof ErrorPacket){
            throw new ResponseException(this.pkt.getTextBodyAsStr());
        }
        return pkt;
    }

    public IPacket getOrThrow(long timeout, TimeUnit unit) throws TimeoutException {
        if (this.pkt == null){
            threads.add(Thread.currentThread());
            LockSupport.parkNanos(unit.toNanos(timeout));
            if (this.pkt == null){
                throw new TimeoutException("obtain response timeout, key is :" + this.responseKey);
            }
        }
        if (this.pkt instanceof ErrorPacket){
            throw new ResponseException(this.pkt.getTextBodyAsStr());
        }
        return this.pkt;
    }

    public void set(IPacket pkt){
        this.pkt = pkt;
        try {
            for (Consumer<IPacket> asyncCall : asyncCalls) {
                asyncCall.accept(this.pkt);
            }
        }finally {
            this._notify();
        }
    }

    public void then(Consumer<IPacket> callback){
        asyncCalls.add(callback);
    }

    private void _notify(){
        for (Thread thread : this.threads) {
            LockSupport.unpark(thread);
        }
        FUTURE_POOL.remove(this.getResponseKey());
    }

    public static void submit(String responseKey,ResponseFuture future){
        future.setResponseKey(responseKey);
        FUTURE_POOL.put(responseKey,future);
    }

    public static void submit(ResponseFuture future){
        FUTURE_POOL.put(future.getResponseKey(),future);
    }

    public static ResponseFuture get(String responseKey){
        return FUTURE_POOL.get(responseKey);
    }

    public static void finish(IPacket packet){
        String responseKey = packet.getResponseKey();
        if (responseKey == null){
            return;
        }
        ResponseFuture responseFuture = ResponseFuture.get(responseKey);
        if (responseFuture == null){
            return;
        }
        responseFuture.set(packet);
    }

}
