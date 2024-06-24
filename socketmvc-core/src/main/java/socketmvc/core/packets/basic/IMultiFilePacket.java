package socketmvc.core.packets.basic;

import socketmvc.core.packets.biz.SockMultiFile;

public interface IMultiFilePacket {

    String MULTI_FILENAMES_KEY = "@mfile";
    String MULTI_FILE_LENS_KEY = "@mfile-len";
    SockMultiFile getMultiFile();
}
