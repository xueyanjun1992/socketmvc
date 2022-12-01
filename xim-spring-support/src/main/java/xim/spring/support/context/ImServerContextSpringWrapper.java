package xim.spring.support.context;

import org.tio.core.TioConfig;
import org.tio.utils.lock.ListWithLock;
import xim.core.ImServer;
import xim.core.config.XIMConfig;
import xim.core.context.IContext;
import xim.core.context.IServerContext;
import xim.core.lambda.DoubleValConsumer;
import xim.core.packets.basic.IPacket;
import java.util.List;


public class ImServerContextSpringWrapper implements IServerContext {

    protected IServerContext target;

    public ImServerContextSpringWrapper() {}

    public void setTarget(IServerContext target) {
        this.target = target;
    }

    @Override
    public Object getAttr(String key) {
        return target.getAttr(key);
    }

    @Override
    public Object setAttr(String key, Object val) {
        return target.setAttr(key,val);
    }

    @Override
    public ImServer getServer() {
        return target.getServer();
    }

    @Override
    public TioConfig getIoConfig() {
        return target.getIoConfig();
    }

    @Override
    public XIMConfig getImConfig() {
        return target.getImConfig();
    }

    @Override
    public List<IContext> getByUser(String user) {
        return target.getByUser(user);
    }

    @Override
    public ListWithLock<IContext> getByUserWithLock(String user) {
        return target.getByUserWithLock(user);
    }

    @Override
    public List<IContext> getByGroup(String group) {
        return target.getByGroup(group);
    }

    @Override
    public ListWithLock<IContext> getByGroupWithLock(String group) {
        return target.getByGroupWithLock(group);
    }

    @Override
    public IContext getByCurrentThread() {
        return target.getByCurrentThread();
    }

    @Override
    public void send(ListWithLock<IContext> contexts, IPacket packet) {
        target.send(contexts,packet);
    }

    @Override
    public void send(List<IContext> contexts, IPacket packet) {
        target.send(contexts,packet);
    }

    @Override
    public void send(IContext context, IPacket packet) {
        target.send(context,packet);
    }

    @Override
    public void sendToUser(String user, IPacket packet) {
        target.sendToUser(user,packet);
    }

    @Override
    public void sendToUserNullable(String user, IPacket packet, DoubleValConsumer<String, IPacket> nullableCall) {
        target.sendToUserNullable(user,packet,nullableCall);
    }

    @Override
    public void sendToGroup(String group, IPacket packet) {
        target.sendToGroup(group,packet);
    }

    @Override
    public void sendToGroupNullable(String group, IPacket packet, DoubleValConsumer<String, IPacket> nullableCall) {
        target.sendToGroupNullable(group,packet,nullableCall);
    }

    @Override
    public void sendToCurrentThread(IPacket packet) {
        target.sendToCurrentThread(packet);
    }

    @Override
    public void bindUser(IContext context, String user) {
        target.bindUser(context,user);
    }

    @Override
    public void bindGroup(IContext context, String group) {
        target.bindGroup(context,group);
    }

    @Override
    public void unbindUser(IContext context, String user) {
        target.unbindUser(context,user);
    }

    @Override
    public void unbindUser(String user) {
        target.unbindUser(user);
    }

    @Override
    public void unbindGroup(IContext context, String group) {
        target.unbindGroup(context,group);
    }

    @Override
    public void unbindGroup(String user, String group) {
        target.unbindGroup(user, group);
    }

    @Override
    public boolean getUserIsOnline(String user) {
        return target.getUserIsOnline(user);
    }

    @Override
    public void close(IContext context) {
        target.close(context);
    }

    @Override
    public void close(List<IContext> contexts) {
        target.close(contexts);
    }

    @Override
    public void close(ListWithLock<IContext> contexts) {
        target.close(contexts);
    }

    @Override
    public void setContextToBlacklist(IContext context) {
        target.setContextToBlacklist(context);
    }

    @Override
    public void delContextFromBlacklist(IContext context) {
        target.delContextFromBlacklist(context);
    }

    @Override
    public boolean isContextInBlacklist(IContext context) {
        return target.isContextInBlacklist(context);
    }
}
