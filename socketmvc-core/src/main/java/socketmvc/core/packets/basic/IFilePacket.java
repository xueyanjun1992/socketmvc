package socketmvc.core.packets.basic;

import socketmvc.core.packets.biz.SockFile;

import java.util.Map;

public interface IFilePacket {

    /*文件名称标识*/
    String FILENAME_KEY = "@file";
    /*文件零件总数标识*/
    String FILE_PART_TOTAL_NUM_KEY = "@file-ptn";
    /*文件零件当前数标识*/
    String FILE_PART_NUM_KEY = "@file-pn";
    /*文件二进制起始索引标识(起始索引和结束索引共同标识了在 packet报文中获取文件的索引区间)*/
    String FILE_PART_START_INDEX_KEY = "@file-psi";
    /*文件二进制结束索引标识(起始索引和结束索引共同标识了在 packet报文中获取文件的索引区间)*/
    String FILE_PART_END_INDEX_KEY = "@file-pse";

    /**
     * 获取文件名
     *
     * @return 文件名
     */
    default String getFilename(){
        return this.getFileBinaryDesc().get(FILENAME_KEY).toString();
    }

    /**
     * 获取文件数
     * @return 文件数
     */
    default int getPartTotalNumber(){
        return this.getIntInFileBinaryDesc(FILE_PART_TOTAL_NUM_KEY);
    }

    default int getPartNumber(){
        return this.getIntInFileBinaryDesc(FILE_PART_NUM_KEY);
    }

    default int getPartStartIndex(){
        return this.getIntInFileBinaryDesc(FILE_PART_START_INDEX_KEY);
    }

    default int getPartEndIndex(){
        return this.getIntInFileBinaryDesc(FILE_PART_END_INDEX_KEY);
    }
    /**
     * 获取文件
     * @return 文件
     */
    default SockFile getFile(){
        SockFile file = new SockFile(getFileBinary(),getFilename());
        int partTotalNumber = getPartTotalNumber();
        if (partTotalNumber > 1){
            file.setPart(true);
            file.setPartTotalNumber(partTotalNumber);
            file.setPartNumber(getPartNumber());
            file.setPartStartIndex(getPartStartIndex());
            file.setPartEndIndex(getPartEndIndex());
        }
        return file;
    }


    private int getIntInFileBinaryDesc(String key){
        Map<String,Object> fileBinaryDesc = getFileBinaryDesc();
        if (fileBinaryDesc != null){
            Object val = fileBinaryDesc.get(key);
            if (val != null){
                return Integer.parseInt(val.toString());
            }
        }
        return 0;
    }

    Map<String,Object> getFileBinaryDesc();

    byte[] getFileBinary();

}
