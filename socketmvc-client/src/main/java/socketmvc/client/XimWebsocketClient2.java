package socketmvc.client;

//import org.tio.websocket.client.WsClient;
//import org.tio.websocket.client.config.WsClientConfig;
import org.tio.websocket.common.WsPacket;

public class XimWebsocketClient2 {

    public void connect() throws Exception {


//        WsClient client = WsClient.create("wss://echo.websocket.org/?encoding=text",
//                new WsClientConfig(
//                        e -> {
//                            System.out.println("emit open");
//                        },
//                        e -> {
//                            WsPacket data = e.data;
//                            System.out.println("recv "+data.getWsBodyText());
//                        },
//                        e -> {
//                            System.out.println(
//                                    String.format("emit close: %d, %s, %s", e.code, e.reason, e.wasClean));
//                        },
//                        e -> {
//                            System.out.println(String.format("emit error: %s", e.msg));
//                        },
//                        Throwable::printStackTrace));
//        client.connect();

        //client.getWs().send();
    }
}
