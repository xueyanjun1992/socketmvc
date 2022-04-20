package xim.core.context;

import org.tio.core.TioConfig;
import xim.core.packets.basic.IPacket;

public interface IContext {

    /**
     * 获取im服务上下文
     * @return context
     */
    IServerContext getServerContext() ;

    IPacket getPacket() ;

    Object getAttr(String key);

    Object setAttr(String key,Object val);

    String getType();

    TioConfig getConfig() ;

    void send(IPacket packet);

    void sendToUser(String user,IPacket packet);

    void sendToGroup(String group,IPacket packet);

    void bindUser(String user);

    void bindGroup(String group);

    void unbindUser(String user);

    void unbindGroup(String group);

    boolean getUserIsOnline(String user);

    void close();

    /**
     * 将客户端设置进黑名单
     */
    void setContextToBlacklist();

    /**
     * 从黑名单中删除客户端
     */
    void delContextFromBlacklist();

    /**
     * 查看客户端是否在黑名单中
     * @return true在黑名单中，false不在
     */
    boolean isContextInBlacklist();

    String getClientIp();

    int getClientPort();
}
