package xim.core.processor.bean.optimizer.ret;

import xim.core.context.IContext;
import xim.core.packets.basic.IPacket;
import xim.core.packets.basic.impl.JsonBinPacket;
import xim.core.packets.basic.impl.JsonObjTextBody;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import xim.core.processor.bean.ProcessorMethodReturn;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DefaultReturnFileArrayValOptimizer extends ProcessorMethodReturn.ValOptimizer{
    @Override
    public IPacket value(IContext context, IPacket packet, Object returnVal) {
        String callback = packet.getEcho();
        JsonObjTextBody textBody = new JsonObjTextBody();
        textBody.setEcho(callback);

        File[] files = (File[]) returnVal;
        List<ImFile> imFiles = new ArrayList<>(files.length);

        try {
            for (File file : files) {
                imFiles.add(new ImFile(file));
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        ImMultiFile multiFile = new ImMultiFile(imFiles);
        try {
            return new JsonBinPacket(textBody , multiFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
