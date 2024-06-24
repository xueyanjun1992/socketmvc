package socketmvc.client.ws;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.handshake.ServerHandshake;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.tio.websocket.common.WsResponse;
import socketmvc.client.session.SocketCliSession;
import socketmvc.core.adapter.SocketComponentAdapter;
import socketmvc.core.codec.IPacketCodec;
import socketmvc.core.config.SocketMvcConfig;
import socketmvc.core.context.ConfigContext;
import socketmvc.core.exception.ResponseException;
import socketmvc.core.filter.AntPathFilterChain;
import socketmvc.core.filter.IFilter;
import socketmvc.core.packets.ErrorPacket;
import socketmvc.core.packets.basic.IPacket;
import socketmvc.core.util.PacketHandler;

import java.lang.reflect.InvocationTargetException;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class WsClient {
    private static Logger log = LoggerFactory.getLogger(WsClient.class);
    protected SocketMvcConfig mvcConfig;

    public WsClient(SocketMvcConfig mvcConfig) {
        this.mvcConfig = mvcConfig;
    }

    public void connect() throws Exception {

        SocketMvcConfig.IpConfig ipConfig = mvcConfig.getIpConfig();
        if (ipConfig == null){
            throw new RuntimeException("ip配置不能为空");
        }
        if (ipConfig.getHost() == null){
            throw new RuntimeException("ip配置的host不能为空");
        }


        // 初始化过滤器链条
        Collection<IFilter> filters = mvcConfig.getFilters();
        if (filters != null && !filters.isEmpty()){
            mvcConfig.getFilterHandler().addFilter(filters);
        }
        // 初始化数据包编解码器
        Collection<IPacketCodec> packetCodecs = mvcConfig.getPacketCodecs();
        if (packetCodecs != null && !packetCodecs.isEmpty()){
            mvcConfig.getProtocolCodecHandler().addProtocolCodec(packetCodecs);
        }

        // 初始化业务处理器
        try {
            Set<String> userPackages = Optional.ofNullable(mvcConfig.getProcessorScanPackage()).orElse(Set.of());
            Set<String> packages = new LinkedHashSet<>(userPackages.size()+1);
            packages.add("socketmvc.core.processor");
            packages.addAll(userPackages);
            mvcConfig.getProcessorMethodHandler().init(packages);
        } catch (InvocationTargetException | NoSuchMethodException | InstantiationException | IllegalAccessException e) {
            log.error("初始化websocket客户端时发生异常===>",e);
            throw new RuntimeException(e);
        }


        WebSocketClient client = getWebSocketClient(ipConfig);
        // 连接到服务器
        client.connect();
    }

    private WebSocketClient getWebSocketClient(SocketMvcConfig.IpConfig ipConfig) throws URISyntaxException {
        WsMsgHandler wsMsgHandler = new WsMsgHandler(mvcConfig);
        // 创建WebSocket客户端实例
        WsIoClient client = new WsIoClient(new URI(ipConfig.getHost()),wsMsgHandler);
        wsMsgHandler.setSession(new SocketCliSession() {
            @Override
            public void send(String msg) {
                client.send(msg);
            }

            @Override
            public void send(byte[] msg) {
                client.send(msg);
            }

            @Override
            public void send(ByteBuffer msg) {
                client.send(msg);
            }

            @Override
            public void reconnect() {
                client.reconnect();
            }

            @Override
            public boolean isConnected() {
                return client.isOpen();
            }

            @Override
            public void close() {
                client.close();
            }
        });
        return client;
    }

    public static class WsIoClient extends WebSocketClient{

        private final WsMsgHandler wsMsgHandler;

        public WsIoClient(URI serverUri, WsMsgHandler wsMsgHandler) {
            super(serverUri);
            this.wsMsgHandler = wsMsgHandler;
        }

        @Override
        public void onOpen(ServerHandshake handshake) {
            wsMsgHandler.onOpen(handshake.getHttpStatus(),handshake.getHttpStatusMessage());
        }

        @Override
        public void onMessage(String message) {
            // 处理接收到的消息
            wsMsgHandler.onMessage(message);
        }

        @Override
        public void onMessage(ByteBuffer bytes) {
            wsMsgHandler.onMessage(bytes);
        }

        @Override
        public void onClose(int code, String reason, boolean remote) {
            try {
                wsMsgHandler.onClose(code,reason,remote);
            }catch (Exception e){
                onError(e);
            }
        }

        @Override
        public void onError(Exception ex) {
            wsMsgHandler.onError(ex);
        }

        @Override
        public void connect() {
            super.connect();
        }
    }
}
