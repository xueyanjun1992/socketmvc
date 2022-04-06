import xim.core.ImServer;
import xim.core.config.DefaultXimConfig;
public class Bootstrap {

    /**
     * 启动程序入口
     */
    public static void main(String[] args) throws Exception {

        DefaultXimConfig defaultXimConfig = new DefaultXimConfig();
        ImServer imServer = new ImServer(defaultXimConfig);
        imServer.start();

    }
}
