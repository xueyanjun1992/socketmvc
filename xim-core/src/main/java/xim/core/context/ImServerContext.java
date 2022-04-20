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

    private final TioConfig ioConfig;

    private final XIMConfig imConfig;

    public ImServerContext(ImServer server, TioConfig config,XIMConfig imConfig) {
        this.server = server;
        this.ioConfig = config;
        this.imConfig = imConfig;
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
        return switch (name){
           case "xim-ws-server" -> "ws";
           case "xim-tcp-server" -> "tcp";
           default -> server.getName();
        };
    }

    protected IContext getImContext(ChannelContext context){
        ImChannelContext imContext = new ImChannelContext(context, getType(context));
        imContext.setServerContext(this);
        return imContext;
    }

    protected List<IContext> getImContext(SetWithLock<ChannelContext> contexts){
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
       return new ListWithLock<>(getByUser(user));
    }

    public List<IContext> getByGroup(String group){
        SetWithLock<ChannelContext> contexts = Tio.getByGroup(ioConfig, group);
        return getImContext(contexts);
    }

    public ListWithLock<IContext> getByGroupWithLock(String group){
        return new ListWithLock<>(getByGroup(group));
    }

    public void send(ListWithLock<IContext> contexts,IPacket packet) {
        contexts.handle((ReadLockHandler<List<IContext>>) iContexts -> {
            for (IContext context : iContexts) {
                send(context,packet);
            }
        });
    }

    public void send(IContext context,IPacket packet){
        context.send(packet);
    }

    public void sendToUser(String user, IPacket packet) {
        send(getByUserWithLock(user),packet);
    }

    public void sendToGroup(String group, IPacket packet) {
        send(getByGroupWithLock(group),packet);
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
        userWithLock.handle((WriteLockHandler<List<IContext>>) iContexts -> {
            for (IContext iContext : iContexts) {
                unbindUser(iContext,user);
            }
        });
    }

    public void unbindGroup(IContext context,String group) {
        context.unbindGroup(group);
    }

    public void unbindGroup(String group,String user) {
        ListWithLock<IContext> userWithLock = getByGroupWithLock(user);
        userWithLock.handle((ReadLockHandler<List<IContext>>) iContexts -> {
            for (IContext iContext : iContexts) {
                unbindGroup(iContext,group);
            }
        });
    }


    public boolean getUserIsOnline(String user) {
        return !getByUser(user).isEmpty();
    }


    public void close(IContext context) {
        context.close();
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
