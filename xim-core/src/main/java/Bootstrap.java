import org.tio.server.TioServer;
import org.tio.server.TioServerConfig;
import org.tio.server.intf.TioServerHandler;
import org.tio.server.intf.TioServerListener;
import org.tio.websocket.server.WsServerStarter;
import xim.core.ImServer;
import xim.core.config.DefaultXimConfig;
import xim.core.principal.server.Const;
import xim.core.principal.server.HelloServerAioHandler;
import xim.core.processor.ProcessorMethodHolder;
import xim.core.ws.WsMsgHandler;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

public class Bootstrap {

    //handler, 包括编码、解码、消息处理
    public static TioServerHandler aioHandler = new HelloServerAioHandler();

    //事件监听器，可以为null，但建议自己实现该接口，可以参考showcase了解些接口
    public static TioServerListener aioListener = null;

    //一组连接共用的上下文对象
    public static TioServerConfig serverTioConfig = new TioServerConfig("hello-tio-server", aioHandler, aioListener);

    //tioServer对象
    public static TioServer tioServer = new TioServer(serverTioConfig);

    //有时候需要绑定ip，不需要则null
    public static String serverIp = null;

    //监听的端口
    public static int serverPort = Const.PORT;


    public static TioServerConfig wsTioConfig = null;

    /**
     * 启动程序入口
     */
    public static void main(String[] args) throws Exception {
       // serverTioConfig.setHeartbeatTimeout(Const.TIMEOUT);
       // tioServer.start(serverIp, serverPort);

        DefaultXimConfig defaultXimConfig = new DefaultXimConfig();
        ImServer imServer = new ImServer(defaultXimConfig);
        imServer.start();

    }
}
