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
import xim.core.tcp.TcpServer;
import xim.core.tcp.TcpMsgHandler;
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

        XIM.serverContext = this.serverContext = new ImServerContext(this,Optional.ofNullable(this.tcpConfig).orElse(this.wsConfig),ximConfig);

        if (ximConfig.getEnableWs()){
            // 配置 websocket server
            WsServerConfig wsServerConfig = new WsServerConfig(ximConfig.getWsPort());
            wsServerConfig.setBindIp(ximConfig.getWsIP());
            WsServerStarter wsServer = new WsServer(wsServerConfig,new WsMsgHandler(this.serverContext));
            wsConfig = wsServer.getTioServerConfig();
            wsConfig.setName("xim-ws-server");

            // 设置ssl
            if (ximConfig.getWsSsl() != null){
                XIMConfig.SSL wsSsl = ximConfig.getWsSsl();
                wsConfig.useSsl(wsSsl.getKeyStoreFile(), wsSsl.getTrustStoreFile(), wsSsl.getPassword());
            }
            this.wsServer =  wsServer.getTioServer();
            wsServer.start();
        }

        if (ximConfig.getEnableTcp()){
            // 配置 tcp server
            tcpConfig = new TioServerConfig("xim-tcp-server", new TcpMsgHandler(this.serverContext), null);
            // 设置ssl
            if (ximConfig.getTcpSsl() != null){
                XIMConfig.SSL tcpSsl = ximConfig.getTcpSsl();
                tcpConfig.useSsl(tcpSsl.getKeyStoreFile(), tcpSsl.getTrustStoreFile(), tcpSsl.getPassword());
            }
            TioServer tcpServer = new TcpServer(tcpConfig);
            this.tcpServer = tcpServer;
            tcpServer.start(ximConfig.getTcpIP(), ximConfig.getTcpPort());
        }

        if (tcpConfig != null && wsConfig != null){
            tcpConfig.share(wsConfig);
        }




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
