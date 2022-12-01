package xim.core.context;

import org.tio.core.ChannelContext;
import org.tio.core.Tio;
import org.tio.core.TioConfig;
import org.tio.utils.lock.ListWithLock;
import org.tio.utils.lock.ReadLockHandler;
import org.tio.utils.lock.SetWithLock;
import org.tio.utils.lock.WriteLockHandler;
import xim.core.ImServer;
import xim.core.config.XIMConfig;
import xim.core.lambda.DoubleValConsumer;
import xim.core.packets.basic.IPacket;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * im服务上下文
 * @author xueyanjun
 */
public class ImServerContext implements IServerContext {

    private final ImServer server;

    private TioConfig ioConfig;

    private final XIMConfig imConfig;

    public ImServerContext(ImServer server, TioConfig config,XIMConfig imConfig) {
        this.server = server;
        this.ioConfig = config;
        this.imConfig = imConfig;
    }

    public void setIoConfig(TioConfig ioConfig){
        this.ioConfig = ioConfig;
    }

    public Object getAttr(String key) {
        return ioConfig.getAttribute(key);
    }


    public Object setAttr(String key, Object val) {
        ioConfig.setAttribute(key,val);
        return val;
    }

    public ImServer getServer() {
        return server;
    }

    public TioConfig getIoConfig() {
        return ioConfig;
    }

    public XIMConfig getImConfig() {
        return imConfig;
    }

    private String getType(ChannelContext context) {
        String name = context.getTioConfig().getName();
        name = name.substring(0,name.lastIndexOf(":"));
        return switch (name){
           case "xim-ws-server" -> "ws";
           case "xim-wss-server" -> "wss";
           case "xim-tcp-server" -> "tcp";
           default -> server.getName();
        };
    }

    protected IContext getImContext(ChannelContext context){
        if (context == null){
            return null;
        }
        ImChannelContext imContext = new ImChannelContext(context, getType(context));
        imContext.setServerContext(this);
        return imContext;
    }

    protected List<IContext> getImContext(SetWithLock<ChannelContext> contexts){
        if (contexts == null || contexts.size() == 0){
            return null;
        }
        List<IContext> imContext = new ArrayList<>(contexts.size());
        contexts.handle((ReadLockHandler<Set<ChannelContext>>) channelContexts -> {
            for (ChannelContext channelContext : channelContexts) {
                imContext.add(getImContext(channelContext));
            }
        });
        return imContext;
    }


    public List<IContext> getByUser(String user){
        SetWithLock<ChannelContext> contexts = Tio.getByUserid(ioConfig, user);
        return getImContext(contexts);
    }

    public ListWithLock<IContext> getByUserWithLock(String user){
        List<IContext> userContexts = getByUser(user);
        if (userContexts == null){
            return null;
        }
       return new ListWithLock<>(userContexts);
    }

    public List<IContext> getByGroup(String group){
        SetWithLock<ChannelContext> contexts = Tio.getByGroup(ioConfig, group);
        return getImContext(contexts);
    }

    public ListWithLock<IContext> getByGroupWithLock(String group){
        List<IContext> userContexts = getByGroup(group);
        if (userContexts == null){
            return null;
        }
        return new ListWithLock<>(userContexts);
    }

    public IContext getByCurrentThread(){
        return ThreadImContextHandler.get();
    }

    public void send(ListWithLock<IContext> contexts,IPacket packet) {
        contexts.handle((ReadLockHandler<List<IContext>>) iContexts -> {
            for (IContext context : iContexts) {
                send(context,packet);
            }
        });
    }

    public void send(List<IContext> contexts,IPacket packet) {
        for (IContext context : contexts) {
            send(context,packet);
        }
    }

    public void send(IContext context,IPacket packet){
        context.send(packet);
    }

    public void sendToUser(String user, IPacket packet) {
        sendToUserNullable(user,packet,(u,p)->{
            throw new RuntimeException(String.format("未找到user[ %s ] , 不能发送数据包",u));
        });
    }

    public void sendToUserNullable(String user, IPacket packet, DoubleValConsumer<String,IPacket> nullableCall){
        ListWithLock<IContext> userWithLock = getByUserWithLock(user);
        if (userWithLock == null || userWithLock.size() == 0){
            if (nullableCall != null){
                nullableCall.accept(user,packet);
            }
            return;
        }
        send(userWithLock,packet);
    }

    public void sendToGroup(String group, IPacket packet) {
        sendToGroupNullable(group,packet,(g,p)->{
            throw new RuntimeException(String.format("未找到group[ %s ] , 不能发送数据包",g));
        });
    }

    public void sendToGroupNullable(String group, IPacket packet, DoubleValConsumer<String,IPacket> nullableCall){
        ListWithLock<IContext> groupWithLock = getByGroupWithLock(group);
        if (groupWithLock == null || groupWithLock.size() == 0){
            if (nullableCall != null){
                nullableCall.accept(group,packet);
            }
            return;
        }
        send(groupWithLock,packet);
    }

    public void sendToCurrentThread(IPacket packet){
        getByCurrentThread().send(packet);
    }

    public void bindUser(IContext context,String user) {
        context.bindUser(user);
    }

    public void bindGroup(IContext context,String group) {
        context.bindGroup(group);
    }

    public void unbindUser(IContext context,String user) {
        context.unbindUser(user);
    }

    public void unbindUser(String user) {
        ListWithLock<IContext> userWithLock = getByUserWithLock(user);
        if (userWithLock == null || userWithLock.size() ==0){
            return;
        }
        userWithLock.handle((WriteLockHandler<List<IContext>>) iContexts -> {
            for (IContext iContext : iContexts) {
                unbindUser(iContext,user);
            }
        });
    }

    public void unbindGroup(IContext context,String group) {
        context.unbindGroup(group);
    }

    public void unbindGroup(String user,String group) {
        ListWithLock<IContext> userWithLock = getByUserWithLock(user);
        if (userWithLock == null || userWithLock.size() ==0){
            return;
        }
        userWithLock.handle((ReadLockHandler<List<IContext>>) iContexts -> {
            for (IContext iContext : iContexts) {
                unbindGroup(iContext,group);
            }
        });
    }


    public boolean getUserIsOnline(String user) {
        List<IContext> users = getByUser(user);
        return user!=null && !users.isEmpty();
    }


    public void close(IContext context) {
        context.close();
    }

    @Override
    public void close(List<IContext> context) {
        for (IContext iContext : context) {
            iContext.close();
        }
    }

    @Override
    public void close(ListWithLock<IContext> context) {
        context.handle((WriteLockHandler<List<IContext>>) iContexts -> {
            for (IContext iContext : iContexts) {
                iContext.close();
            }
        });
    }

    /**
     * 将客户端设置进黑名单
     *
     * @param context 网络连接上下文
     */
    @Override
    public void setContextToBlacklist(IContext context) {
        context.setContextToBlacklist();
    }

    /**
     * 从黑名单中删除客户端
     *
     * @param context 网络连接上下文
     */
    @Override
    public void delContextFromBlacklist(IContext context) {
        context.delContextFromBlacklist();
    }

    /**
     * 查看客户端是否在黑名单中
     *
     * @param context 网络连接上下文
     * @return true在黑名单中，false不在
     */
    @Override
    public boolean isContextInBlacklist(IContext context) {
        return context.isContextInBlacklist();
    }

}
