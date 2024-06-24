package socketmvc.core.packets;

import socketmvc.core.packets.basic.JsonBasicPacket;
import socketmvc.core.packets.basic.impl.JsonBinPacket;
import socketmvc.core.packets.basic.impl.JsonObjTextBody;
import socketmvc.core.packets.basic.impl.JsonSimplePacket;
import socketmvc.core.packets.biz.SockFile;
import socketmvc.core.packets.biz.SockMultiFile;

import java.io.File;
import java.util.List;

public class ImPacketStaticFactory {

    private static JsonObjTextBody createTextBody(Object param){
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setBody(param);
        return textBody;
    }

    public static JsonBasicPacket createSimplePacket(Object param){
        return new JsonSimplePacket(createTextBody(param));
    }


    public static JsonBasicPacket createBinPacket(Object param, byte[] binBody){
        return new JsonBinPacket(createTextBody(param),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object param, File binBody) {
        return createBinPacket(param,new SockFile(binBody));
    }

    public static JsonBasicPacket createBinPacket(Object param, SockFile binBody) {
        return new JsonBinPacket(createTextBody(param),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object param, SockMultiFile binBody) {
        return new JsonBinPacket(createTextBody(param),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object param, List<SockFile> binBody) {
        return createBinPacket(param,new SockMultiFile(binBody));
    }
}
