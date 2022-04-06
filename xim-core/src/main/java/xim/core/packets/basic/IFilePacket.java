package xim.core.packets.basic;

import xim.core.packets.biz.ImFile;

public interface IFilePacket {

    String FILENAME_KEY = "@file";
    String FILE_PART_TOTAL_NUM_KEY = "@file-ptn";
    String FILE_PART_NUM_KEY = "@file-pn";
    String FILE_PART_START_INDEX_KEY = "@file-psi";
    String FILE_PART_END_INDEX_KEY = "@file-pse";

    /**
     * 获取文件名
     *
     * @return 文件名
     */
    default String getFilename(){
        return this.getTextBody().getString(FILENAME_KEY);
    }

    /**
     * 获取文件数
     * @return 文件数
     */
    default int getPartTotalNumber(){
        return this.getIntInTextBody(FILE_PART_TOTAL_NUM_KEY);
    }

    default int getPartNumber(){
        return this.getIntInTextBody(FILE_PART_NUM_KEY);
    }

    default int getPartStartIndex(){
        return this.getIntInTextBody(FILE_PART_START_INDEX_KEY);
    }

    default int getPartEndIndex(){
        return this.getIntInTextBody(FILE_PART_END_INDEX_KEY);
    }
    /**
     * 获取文件
     * @return 文件
     */
    default ImFile getFile(){
        ImFile file = new ImFile(getBinBody(),getFilename());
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


    private int getIntInTextBody(String key){
        TextBodyObject textBodyAsJSON = getTextBody();
        if (textBodyAsJSON != null){
            return textBodyAsJSON.getIntValue(key);
        }
        return 0;
    }

    TextBodyObject getTextBody();

    byte[] getBinBody();

}
