package xim.core.packets;

import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.util.JsonKit;

import java.io.File;
import java.io.IOException;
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

    public static JsonBasicPacket createBinPacket(Object param, File binBody) throws IOException {
        return createBinPacket(param,new ImFile(binBody));
    }

    public static JsonBasicPacket createBinPacket(Object param, ImFile binBody) throws IOException {
        return new JsonBinPacket(createTextBody(param),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object param, ImMultiFile binBody) throws IOException {
        return new JsonBinPacket(createTextBody(param),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object param, List<ImFile> binBody) throws IOException {
        return createBinPacket(param,new ImMultiFile(binBody));
    }
}
