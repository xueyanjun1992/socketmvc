package xim.core.util;

import org.checkerframework.checker.units.qual.C;
import xim.core.adapter.ImComponentAdapter;
import xim.core.packets.basic.IPacket;

import java.nio.ByteBuffer;

public class PacketHandler {

    private final ImComponentAdapter componentAdapter;

    public PacketHandler(ImComponentAdapter componentAdapter) {
        this.componentAdapter = componentAdapter;
    }

    public ByteBuffer toByteBuffer(IPacket packet){
        return componentAdapter.identifyCodec(packet).encode(packet);
    }

    public IPacket toPacket(ByteBuffer buffer){
        return componentAdapter.identifyCodec(buffer).decode(buffer);
    }
}
