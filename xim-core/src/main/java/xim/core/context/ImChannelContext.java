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

    /**
     * 获取im服务上下文
     * @return context
     */
    @Override
    public IServerContext getServerContext() {
        return serverContext;
    }

    public void setServerContext(IServerContext serverContext) {
        this.serverContext = serverContext;
    }

    /**
     * 当前数据包
     * 当接受到客户端的数据包之后，该函数返回的就是当前接受到的数据包
     * @return packet
     */
    public IPacket getPacket() {
        return packet;
    }

    public void setPacket(IPacket packet) {
        this.packet = packet;
    }

    /**
     * 获取附加值
     * @param key k
     * @return v
     */
    public Object getAttr(String key){
       return target.get(key);
    }


    /**
     * 设置附加值
     * @param key k
     * @param val v
     * @return v
     */
    public Object setAttr(String key,Object val){
         target.set(key,val);
         return val;
    }

    @Override
    public Object removeAttr(String key) {
        Object attr = getAttr(key);
        target.remove(key);
        return attr;
    }

    public String getType() {
        return type;
    }

    public TioConfig getIoConfig() {
        return target.getTioConfig();
    }

    /**
     * 发送数据包到当前context
     * @param packet 数据包
     */
    public void send(IPacket packet){
        Tio.send(target,wrapPacket(packet));
    }

    public boolean sendToUser(String user,IPacket packet){
       return Tio.sendToUser(getIoConfig(),user,wrapPacket(packet));
    }

    public void sendToGroup(String group,IPacket packet){
        Tio.sendToGroup(getIoConfig(),group,wrapPacket(packet));
    }

    public void bindUser(String user){
        Tio.bindUser(target,user);
    }

    public void bindGroup(String group){
        Tio.bindGroup(target,group);
    }

    public void unbindUser(String user){
        Tio.unbindUser(getIoConfig(),user);
    }

    public void unbindGroup(String group){
        Tio.unbindGroup(group,target);
    }

    public boolean getUserIsOnline(String user) {
        SetWithLock<ChannelContext> us = Tio.getByUserid(getIoConfig(), user);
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
        Tio.IpBlacklist.add(getIoConfig(),getClientIp());
    }

    /**
     * 从黑名单中删除客户端
     */
    @Override
    public void delContextFromBlacklist() {
        Tio.IpBlacklist.remove(getIoConfig(),getClientIp());
    }

    /**
     * 查看客户端是否在黑名单中
     *
     * @return true在黑名单中，false不在
     */
    @Override
    public boolean isContextInBlacklist() {
        return Tio.IpBlacklist.isInBlacklist(getIoConfig(),getClientIp());
    }

    @Override
    public String getClientIp() {
        return target.getClientNode().getIp();
    }

    @Override
    public int getClientPort() {
        return target.getClientNode().getPort();
    }

    public ChannelContext getTarget() {
        return target;
    }

    private IOPacket wrapPacket(IPacket packet){
        if (packet == null){
            return null;
        }
        // 当前要发送的数据包中未标识cmd命令码的情况下
        if (StringUtils.isEmpty(packet.getCommand())){
            // 优先从本context对象中取持有的数据包，将要发送的包的cmd与context数据包设置为一致
            boolean success = setPacketCmd(this.getPacket(), packet);
            if (!success){
                // 当从本context设置cmd失败后, 从线程对象中获取当前线程持有的context,并再次尝试设置cmd
                ImChannelContext threadContext = ThreadImContextHandler.get();
                if (threadContext != null){
                    setPacketCmd(threadContext.getPacket(),packet);
                }
            }
        }
        return new IOPacket(packet);
    }

    private boolean setPacketCmd(IPacket origin,IPacket target){
        if (origin != null){
            target.setCommand(origin.getCommand());
            return true;
        }
        return false;
    }
}
