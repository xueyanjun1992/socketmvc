package xim.core;

import org.tio.server.TioServer;
import org.tio.server.TioServerConfig;
import org.tio.websocket.server.WsServerConfig;
import org.tio.websocket.server.WsServerStarter;
import xim.core.codec.IPacketCodec;
import xim.core.config.XIMConfig;
import xim.core.context.IServerContext;
import xim.core.context.ImServerContext;
import xim.core.filter.IFilter;
import xim.core.tcp.TcpMsgHandler;
import xim.core.tcp.TcpServer;
import xim.core.ws.WsMsgHandler;
import xim.core.ws.WsServer;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

/**
 * im服务启动类
 * @author xueyanjun
 */
public class ImServer {

    protected String name;

    protected XIMConfig ximConfig;

    protected TioServerConfig wsConfig = null;

    protected TioServerConfig tcpConfig = null;

    protected TioServer wsServer = null;

    protected TioServer tcpServer = null;

    protected IServerContext serverContext = null;

    public ImServer(XIMConfig ximConfig) {
        this.ximConfig = ximConfig;
        this.name = "xim-server";
    }

    public ImServer(String name, XIMConfig ximConfig) {
        this.name = name;
        this.ximConfig = ximConfig;
    }

    public String getName() {
        return name;
    }

    public IServerContext getServerContext() {
        return serverContext;
    }

    /**
     * 启动xim server
     * @throws Exception ex
     */
    public void start() throws Exception {

        if (!ximConfig.getEnableWs() && !ximConfig.getEnableTcp()){
            throw new RuntimeException("websocket 和 tcp 服务至少开启一个");
        }

        // 初始化过滤器链条
        Collection<IFilter> filters = ximConfig.getFilters();
        if (filters != null && !filters.isEmpty()){
            ximConfig.getFilterHandler().addFilter(filters);
        }
        // 初始化数据包编解码器
        Collection<IPacketCodec> packetCodecs = ximConfig.getPacketCodecs();
        if (packetCodecs != null && !packetCodecs.isEmpty()){
            ximConfig.getProtocolCodecHandler().addProtocolCodec(packetCodecs);
        }

        // 初始化业务处理器
        try {
            Set<String> userPackages = Optional.ofNullable(ximConfig.getProcessorScanPackage()).orElse(Set.of());
            Set<String> packages = new LinkedHashSet<>(userPackages.size()+1);
            packages.add("xim.core.processor");
            packages.addAll(userPackages);
            ximConfig.getProcessorMethodHandler().init(packages);
        } catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }


        ImServerContext _serverContext = new ImServerContext(this,null,ximConfig);
        if (ximConfig.getEnableWs()){
            // 配置 websocket server
            WsMsgHandler wsMsgHandler = new WsMsgHandler(_serverContext);
            WsServerConfig wsServerConfig = new WsServerConfig(ximConfig.getWsPort());
            wsServerConfig.setBindIp(ximConfig.getWsIP());
            WsServerStarter wsServer = new WsServer(wsServerConfig,wsMsgHandler);
            wsConfig = wsServer.getTioServerConfig();
            wsConfig.setName("xim-ws-server");
            wsConfig.setHeartbeatTimeout(600000); // 十分钟没有收发报文则移除连接
            // 设置ssl
            XIMConfig.SSL wsSsl = ximConfig.getWsSsl();
            if (wsSsl != null){
                wsConfig.useSsl(wsSsl.getKeyStoreFile(), wsSsl.getTrustStoreFile(), wsSsl.getPassword());
            }
            this.wsServer =  wsServer.getTioServer();
        }

        if (ximConfig.getEnableTcp()){
            // 配置 tcp server
            tcpConfig = new TioServerConfig("xim-tcp-server", new TcpMsgHandler(_serverContext), null);
            // 十分钟没有收发报文则移除连接
            tcpConfig.setHeartbeatTimeout(600000);
            // 设置ssl
            XIMConfig.SSL tcpSsl = ximConfig.getTcpSsl();
            if (tcpSsl != null){
                tcpConfig.useSsl(tcpSsl.getKeyStoreFile(), tcpSsl.getTrustStoreFile(), tcpSsl.getPassword());
            }
            this.tcpServer = new TcpServer(tcpConfig);
        }

        if (tcpConfig != null && wsConfig != null){
            tcpConfig.share(wsConfig);
        }

        if (this.wsServer != null){
            _serverContext.setIoConfig(wsConfig);
            this.wsServer.start(ximConfig.getWsIP(), ximConfig.getWsPort());
        }
        if (this.tcpServer != null){
            if (_serverContext.getIoConfig() == null){
                _serverContext.setIoConfig(tcpConfig);
            }
            this.tcpServer.start(ximConfig.getTcpIP(), ximConfig.getTcpPort());
        }

        XIM.serverContext = this.serverContext = _serverContext;

    }


    /**
     * 关闭xim server
     * @param wsStop 是否关闭websocket server
     * @param tcpStop 是否关闭tcp server
     */
    public void stop(boolean wsStop,boolean tcpStop){

        if (wsStop && wsServer != null){
            wsServer.stop();
        }
        if (tcpStop && tcpServer != null){
            tcpServer.stop();
        }
        XIM.serverContext = this.serverContext = null;
    }

    public void stop(){
        stop(true,true);
    }

}
