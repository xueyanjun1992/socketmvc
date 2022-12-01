package xim.core.context;

import org.tio.core.TioConfig;
import org.tio.utils.lock.ListWithLock;
import xim.core.ImServer;
import xim.core.config.XIMConfig;
import xim.core.lambda.DoubleValConsumer;
import xim.core.packets.basic.IPacket;
import java.util.List;

public interface IServerContext {

    Object getAttr(String key);
    Object setAttr(String key, Object val);
    ImServer getServer();
    TioConfig getIoConfig();
    XIMConfig getImConfig();
    List<IContext> getByUser(String user);
    ListWithLock<IContext> getByUserWithLock(String user);
    List<IContext> getByGroup(String group);
    ListWithLock<IContext> getByGroupWithLock(String group);
    IContext getByCurrentThread();
    void send(ListWithLock<IContext> contexts, IPacket packet);
    void send(List<IContext> contexts,IPacket packet);
    void send(IContext context,IPacket packet);
    void sendToUser(String user, IPacket packet);
    void sendToUserNullable(String user, IPacket packet, DoubleValConsumer<String,IPacket> nullableCall);
    void sendToGroup(String group, IPacket packet);
    void sendToGroupNullable(String group, IPacket packet, DoubleValConsumer<String,IPacket> nullableCall);
    void sendToCurrentThread(IPacket packet);
    void bindUser(IContext context,String user);
    void bindGroup(IContext context,String group);
    void unbindUser(IContext context,String user);
    void unbindUser(String user);
    void unbindGroup(IContext context,String group);
    void unbindGroup(String user,String group);
    boolean getUserIsOnline(String user);
    void close(IContext context);
    void close(List<IContext> context);
    void close(ListWithLock<IContext> context);

    /**
     * 将客户端设置进黑名单
     */
    void setContextToBlacklist(IContext context);

    /**
     * 从黑名单中删除客户端
     */
    void delContextFromBlacklist(IContext context);

    /**
     * 查看客户端是否在黑名单中
     * @return true在黑名单中，false不在
     */
    boolean isContextInBlacklist(IContext context);

}
