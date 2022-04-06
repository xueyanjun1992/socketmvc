package xim.core.packets;

import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonSimplePacket;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.util.JsonKit;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ImPacketFactory {

    public static JsonBasicPacket createSimplePacket(Object textBody){
        return new JsonSimplePacket(JsonKit.toJSONString(textBody));
    }


    public static JsonBasicPacket createBinPacket(Object textBody, byte[] binBody){
        return new JsonBinPacket(JsonKit.toJSONString(textBody),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object textBody, File binBody) throws IOException {
        return createBinPacket(textBody,new ImFile(binBody));
    }

    public static JsonBasicPacket createBinPacket(Object textBody, ImFile binBody) throws IOException {
        return new JsonBinPacket(JsonKit.toJSONString(textBody),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object textBody, ImMultiFile binBody) throws IOException {
        return new JsonBinPacket(JsonKit.toJSONString(textBody),binBody);
    }

    public static JsonBasicPacket createBinPacket(Object textBody, List<ImFile> binBody) throws IOException {
        return createBinPacket(textBody,new ImMultiFile(binBody));
    }
}
