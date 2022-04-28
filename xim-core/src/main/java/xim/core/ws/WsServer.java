package xim.core.ws;

import org.tio.core.intf.TioUuid;
import org.tio.server.TioServer;
import org.tio.utils.thread.pool.SynThreadPoolExecutor;
import org.tio.websocket.server.WsServerConfig;
import org.tio.websocket.server.WsServerStarter;
import org.tio.websocket.server.handler.IWsMsgHandler;
import xim.core.tcp.TcpServer;

import java.io.IOException;
import java.util.concurrent.ThreadPoolExecutor;

public class WsServer extends WsServerStarter {

    private  TioServer server;

    public WsServer(int port, IWsMsgHandler wsMsgHandler) throws IOException {
        super(port, wsMsgHandler);
    }

    public WsServer(int port, IWsMsgHandler wsMsgHandler, SynThreadPoolExecutor tioExecutor, ThreadPoolExecutor groupExecutor) throws IOException {
        super(port, wsMsgHandler, tioExecutor, groupExecutor);
    }

    public WsServer(WsServerConfig wsServerConfig, IWsMsgHandler wsMsgHandler) throws IOException {
        super(wsServerConfig, wsMsgHandler);
    }

    public WsServer(WsServerConfig wsServerConfig, IWsMsgHandler wsMsgHandler, SynThreadPoolExecutor tioExecutor, ThreadPoolExecutor groupExecutor) throws IOException {
        super(wsServerConfig, wsMsgHandler, tioExecutor, groupExecutor);
    }

    public WsServer(WsServerConfig wsServerConfig, IWsMsgHandler wsMsgHandler, TioUuid tioUuid, SynThreadPoolExecutor tioExecutor, ThreadPoolExecutor groupExecutor) throws IOException {
        super(wsServerConfig, wsMsgHandler, tioUuid, tioExecutor, groupExecutor);
    }

    public TioServer getTioServer() {
        if (this.server == null){
            this.server = new TcpServer(super.getTioServerConfig());
        }
        return server;
    }

    public void start() throws IOException {
        getTioServer().start(super.getWsServerConfig().getBindIp(), super.getWsServerConfig().getBindPort());
    }
}
