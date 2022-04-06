package xim.core.packets.basic;

import xim.core.packets.biz.ImMultiFile;

public interface IMultiFilePacket {

    String MULTI_FILENAMES_KEY = "@mfile";
    String MULTI_FILE_LENS_KEY = "@mfile-len";
    ImMultiFile getMultiFile();
}
