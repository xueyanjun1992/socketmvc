package xim.core;

import org.tio.core.Node;
import org.tio.server.TioServerConfig;
import org.tio.websocket.server.WsServerConfig;
import org.tio.websocket.server.WsServerStarter;
import xim.core.codec.IPacketCodec;
import xim.core.config.IpConfigType;
import xim.core.config.XIMConfig;
import xim.core.context.IServerContext;
import xim.core.context.ImServerContext;
import xim.core.filter.IFilter;
import xim.core.tcp.TcpMsgHandler;
import xim.core.tcp.TcpServer;
import xim.core.ws.WsMsgHandler;
import xim.core.ws.WsServer;
import java.lang.reflect.InvocationTargetException;
import java.util.*;
import java.util.function.Predicate;

/**
 * im服务启动类
 * @author xueyanjun
 */
public class ImServer {

    protected String name;

    protected XIMConfig ximConfig;

    protected List<TioServerConfig> ioConfigs = new ArrayList<>();

    protected List<IoServer> ioServers = new ArrayList<>();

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

        List<? extends XIMConfig.IpConfig> ipConfigs = ximConfig.getIpConfigs();

        if (ipConfigs == null || ipConfigs.size() == 0){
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
        WsMsgHandler wsMsgHandler = null;
        TcpMsgHandler tcpMsgHandler = null;
        for (XIMConfig.IpConfig config : ipConfigs) {
            if (!config.isEnable()){
                continue;
            }
            IpConfigType type = config.getType();
            switch (type){
                case WEB_SOCKET:
                    // 配置 websocket server
                    if (wsMsgHandler == null){
                        wsMsgHandler = new WsMsgHandler(_serverContext);
                    }
                    WsServerConfig wsServerConfig = new WsServerConfig(config.getPort());
                    wsServerConfig.setBindIp(config.getIP());
                    WsServerStarter wsServer = new WsServer(wsServerConfig,wsMsgHandler);
                    TioServerConfig wsConfig = wsServer.getTioServerConfig();
                    // 设置ssl
                    XIMConfig.SSL wsSsl = config.getSsl();
                    if (wsSsl != null){
                        wsConfig.useSsl(wsSsl.getKeyStoreFile(), wsSsl.getTrustStoreFile(), wsSsl.getPassword());
                        wsConfig.setName("xim-wss-server:"+config.getPort());
                    }else {
                        wsConfig.setName("xim-ws-server:"+config.getPort());
                    }
                    wsConfig.setHeartbeatTimeout(600000); // 十分钟没有收发报文则移除连接
                    ioConfigs.add(wsConfig);
                    ioServers.add(new IoServer(wsServer.getTioServer(),new Node(config.getIP(),config.getPort())));
                    _serverContext.setIoConfig(wsConfig);
                    break;
                case TCP:
                    if (tcpMsgHandler == null){
                        tcpMsgHandler = new TcpMsgHandler(_serverContext);
                    }
                    // 配置 tcp server
                    TioServerConfig tcpConfig = new TioServerConfig(
                            "xim-tcp-server:"+config.getPort(), tcpMsgHandler, null);
                    // 十分钟没有收发报文则移除连接
                    tcpConfig.setHeartbeatTimeout(600000);
                    // 设置ssl
                    XIMConfig.SSL tcpSsl = config.getSsl();
                    if (tcpSsl != null){
                        tcpConfig.useSsl(tcpSsl.getKeyStoreFile(), tcpSsl.getTrustStoreFile(), tcpSsl.getPassword());
                    }
                    ioConfigs.add(tcpConfig);
                    ioServers.add(new IoServer(new TcpServer(tcpConfig),new Node(config.getIP(),config.getPort())));
                    if (_serverContext.getIoConfig() == null){
                        _serverContext.setIoConfig(tcpConfig);
                    }
                    break;
                case UDP:
                    break;
            }
        }

        // 多个服务启动时共享配置
        if (ioConfigs.size() > 1){
            TioServerConfig head = ioConfigs.get(0);
            for (int i = 1; i < ioConfigs.size(); i++) {
                TioServerConfig config = ioConfigs.get(i);
                head.share(config);
            }
        }

        if (ioServers.size() > 0){
            for (IoServer ioServer : ioServers) {
                ioServer.start();
            }
        }
        XIM.serverContext = this.serverContext = _serverContext;
    }


    /**
     * 关闭xim server
     */
    public void stop(Predicate<Node> predicate){
        if (ioServers.size() > 0){
            for (IoServer ioServer : ioServers) {
                if (predicate.test(ioServer.getServerNode())){
                    ioServer.stop();
                }
            }
        }
        XIM.serverContext = this.serverContext = null;
    }

    public void stop(){
        stop(node -> true);
    }

}
