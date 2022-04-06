package xim.core.context;

import org.tio.core.TioConfig;
import xim.core.packets.basic.IPacket;

public class ImChannelContextThreadWrapper extends ImChannelContext {

    private ImChannelContext getContext(){
        return ThreadImContextHandler.get();
    }

    @Override
    public IPacket getPacket() {
        return getContext().getPacket();
    }

    @Override
    public void setPacket(IPacket packet) {
        getContext().setPacket(packet);
    }

    @Override
    public Object getAttr(String key) {
        return getContext().getAttr(key);
    }

    @Override
    public Object setAttr(String key, Object val) {
        return getContext().setAttr(key, val);
    }

    @Override
    public String getType() {
        return getContext().getType();
    }

    @Override
    public TioConfig getConfig() {
        return getContext().getConfig();
    }

    @Override
    public void send(IPacket packet) {
        getContext().send(packet);
    }

    @Override
    public void sendToUser(String user, IPacket packet) {
        getContext().sendToUser(user, packet);
    }

    @Override
    public void sendToGroup(String group, IPacket packet) {
        getContext().sendToGroup(group, packet);
    }

    @Override
    public void bindUser(String user) {
        getContext().bindUser(user);
    }

    @Override
    public void bindGroup(String group) {
        getContext().bindGroup(group);
    }

    @Override
    public void unbindUser(String user) {
        getContext().unbindUser(user);
    }

    @Override
    public void unbindGroup(String group) {
        getContext().unbindGroup(group);
    }

    @Override
    public boolean getUserIsOnline(String user) {
        return getContext().getUserIsOnline(user);
    }

    @Override
    public void close() {
        getContext().close();
    }
}
