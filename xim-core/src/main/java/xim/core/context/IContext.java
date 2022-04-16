package xim.core.context;

import org.tio.core.TioConfig;
import xim.core.packets.basic.IPacket;

public interface IContext {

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
}
