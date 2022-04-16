package xim.core.context;

import org.tio.core.TioConfig;
import org.tio.utils.lock.ListWithLock;
import xim.core.ImServer;
import xim.core.config.XIMConfig;
import xim.core.packets.basic.IPacket;
import java.util.List;

public interface IServerContext {

    public Object getAttr(String key);

    public Object setAttr(String key, Object val);

    public ImServer getServer();

    public TioConfig getIoConfig();

    public XIMConfig getImConfig();

    public List<IContext> getByUser(String user);

    public ListWithLock<IContext> getByUserWithLock(String user);

    public List<IContext> getByGroup(String group);

    public ListWithLock<IContext> getByGroupWithLock(String group);

    public void send(ListWithLock<IContext> contexts, IPacket packet);

    public void send(IContext context,IPacket packet);

    public void sendToUser(String user, IPacket packet);

    public void sendToGroup(String group, IPacket packet);

    public void bindUser(IContext context,String user);

    public void bindGroup(IContext context,String group);

    public void unbindUser(IContext context,String user);

    public void unbindUser(String user);

    public void unbindGroup(IContext context,String group);

    public void unbindGroup(String group,String user);

    public boolean getUserIsOnline(String user);

    public void close(IContext context);

}
