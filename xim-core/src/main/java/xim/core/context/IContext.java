package xim.core.context;

import org.tio.core.TioConfig;
import xim.core.packets.basic.IPacket;

public interface IContext {

    /**
     * 获取im服务上下文
     * @return context
     */
    IServerContext getServerContext() ;

    /**
     * 当前数据包
     * 当接受到客户端的数据包之后，该函数返回的就是当前接受到的数据包
     * @return packet
     */
    IPacket getPacket() ;

    /**
     * 获取附加值
     * @param key k
     * @return v
     */
    Object getAttr(String key);

    /**
     * 设置附加值
     * @param key k
     * @param val v
     * @return v
     */
    Object setAttr(String key,Object val);

    /**
     * 删除附加值
     * @param key k
     * @return 被删除的值
     */
    Object removeAttr(String key);

    String getType();

    TioConfig getIoConfig() ;

    /**
     * 发送数据包到当前context
     * @param packet 数据包
     */
    void send(IPacket packet);

    /**
     * 将数据包发送到绑定user的context
     * @param user user
     * @param packet 数据包
     * @return 发送是否成功
     */
    boolean sendToUser(String user,IPacket packet);

    void sendToGroup(String group,IPacket packet);

    /**
     * 将当前context绑定到user
     * @param user user
     */
    void bindUser(String user);

    /**
     * 将当前context绑定到group
     * @param group group
     */
    void bindGroup(String group);

    /**
     * 当前context与user解绑
     * @param user user
     */
    void unbindUser(String user);

    /**
     * 当前context与group解绑
     * @param group group
     */
    void unbindGroup(String group);

    /**
     * 关闭当前context
     * 注意：关闭意味着彻底抛弃链接，关闭后就不能再发送消息了
     */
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
