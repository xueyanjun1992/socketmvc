package xim.core.context;

import org.tio.core.ChannelContext;
import org.tio.core.Tio;
import org.tio.core.TioConfig;
import org.tio.utils.lock.SetWithLock;
import xim.core.packets.IOPacket;
import xim.core.packets.basic.IPacket;
import xim.core.util.StringUtils;

public class ImChannelContext implements IContext {

    private ChannelContext target;

    private String type;

    private IPacket packet;

    private IServerContext serverContext;

    protected ImChannelContext(){};

    public ImChannelContext(ChannelContext target,String type) {
        this.target = target;
        this.type = type;
    }

    @Override
    public IServerContext getServerContext() {
        return serverContext;
    }

    public void setServerContext(IServerContext serverContext) {
        this.serverContext = serverContext;
    }

    public IPacket getPacket() {
        return packet;
    }

    public void setPacket(IPacket packet) {
        this.packet = packet;
    }

    public Object getAttr(String key){
       return target.get(key);
    }

    public Object setAttr(String key,Object val){
         target.set(key,val);
         return val;
    }

    public String getType() {
        return type;
    }

    public TioConfig getConfig() {
        return target.getTioConfig();
    }

    public void send(IPacket packet){
        Tio.send(target,wrapPacket(packet));
    }

    public void sendToUser(String user,IPacket packet){
        Tio.sendToUser(getConfig(),user,wrapPacket(packet));
    }

    public void sendToGroup(String group,IPacket packet){
        Tio.sendToGroup(getConfig(),group,wrapPacket(packet));
    }

    public void bindUser(String user){
        Tio.bindUser(target,user);
    }

    public void bindGroup(String group){
        Tio.bindGroup(target,group);
    }

    public void unbindUser(String user){
        Tio.unbindUser(getConfig(),user);
    }

    public void unbindGroup(String group){
        Tio.unbindGroup(group,target);
    }

    @Override
    public boolean getUserIsOnline(String user) {
        SetWithLock<ChannelContext> us = Tio.getByUserid(getConfig(), user);
        return us != null && us.size() > 0;
    }

    public void close(){
        Tio.close(target,null);
    }

    /**
     * 将客户端设置进黑名单
     */
    @Override
    public void setContextToBlacklist() {
        Tio.IpBlacklist.add(getConfig(),getClientIp());
    }

    /**
     * 从黑名单中删除客户端
     */
    @Override
    public void delContextFromBlacklist() {
        Tio.IpBlacklist.remove(getConfig(),getClientIp());
    }

    /**
     * 查看客户端是否在黑名单中
     *
     * @return true在黑名单中，false不在
     */
    @Override
    public boolean isContextInBlacklist() {
        return Tio.IpBlacklist.isInBlacklist(getConfig(),getClientIp());
    }

    @Override
    public String getClientIp() {
        return target.getClientNode().getIp();
    }

    @Override
    public int getClientPort() {
        return target.getClientNode().getPort();
    }

    private IOPacket wrapPacket(IPacket packet){
        if (StringUtils.isEmpty(packet.getCommand())){
            IPacket thisPacket = this.getPacket();
            if (thisPacket != null){
                packet.setCommand(thisPacket.getCommand());
            }
        }
        return new IOPacket(packet);
    }
}
