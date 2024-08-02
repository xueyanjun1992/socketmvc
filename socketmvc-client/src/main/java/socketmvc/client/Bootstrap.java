package socketmvc.client;

import socketmvc.client.config.DefMvcConfig;
import socketmvc.client.config.WsIpConfig;
import socketmvc.client.ws.WsClient;

public class Bootstrap {

    public static void main(String[] args) throws Exception {
        WsIpConfig wsIpConfig = new WsIpConfig("ws://127.0.0.1:6790");
        DefMvcConfig defMvcConfig = new DefMvcConfig(wsIpConfig);
        WsClient wsClient = new WsClient(defMvcConfig);
        wsClient.connect();

    }
}
