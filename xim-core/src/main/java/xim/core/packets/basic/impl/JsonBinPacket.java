package xim.core.packets.basic.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import xim.core.packets.basic.IFilePacket;
import xim.core.packets.basic.IMultiFilePacket;
import xim.core.packets.basic.JsonBasicPacket;
import xim.core.packets.basic.Protocol;
import xim.core.packets.biz.ImFile;
import xim.core.packets.biz.ImMultiFile;
import java.io.IOException;
import java.io.Serial;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JsonBinPacket extends JsonBasicPacket implements IFilePacket, IMultiFilePacket, Serializable {

    @Serial
    private static final long serialVersionUID = -8655453456889L;

    // 规定当该key取值是 0的时候代表是单文件上传，1的时候代表多文件上传
    final static String FILE_TYPE_KEY = "@file-up-type";

    protected ImFile file;
    protected ImMultiFile multiFile;

    public JsonBinPacket(JsonObjTextBody textBody, byte[] binBody) {
        this.textBody = textBody;
        this.binBody = binBody;
    }

    public JsonBinPacket(JsonObjTextBody textBody, ImMultiFile files) throws IOException {
        this.textBody = textBody;
        int totalLen = 0;
        for (ImFile imFile : files) {
            totalLen = totalLen+imFile.getSize();
        }
        ByteBuffer buffer = ByteBuffer.allocate(totalLen);
        JSONArray filenames = new JSONArray();
        JSONArray fileLengths = new JSONArray();
        for (ImFile imFile : files) {
            filenames.add(imFile.getFileName());
            fileLengths.add(imFile.getSize());
            buffer.put(imFile.getBytes());
        }
        this.binBody = buffer.array();
        this.multiFile = files;

        this.getTextBodyAsObj().setHeader(MULTI_FILENAMES_KEY, filenames);
        this.getTextBodyAsObj().setHeader(MULTI_FILE_LENS_KEY, fileLengths);
        this.getTextBodyAsObj().setHeader(FILE_TYPE_KEY, 1);
    }

    public JsonBinPacket(JsonObjTextBody textBody, ImFile file) throws IOException {
        this.textBody = textBody;
        this.file = file;
        this.binBody = file.getBytes();
        this.getTextBodyAsObj().setHeader(FILENAME_KEY, file.getFileName());
        this.getTextBodyAsObj().setHeader(FILE_TYPE_KEY, 0);
    }



    @Override
    public byte protocolVersion() {
        return Protocol.JSON_TEXT_BIN_CONTENT.getVersion();
    }

    @Override
    public String protocolName() {
        return Protocol.JSON_TEXT_BIN_CONTENT.getName();
    }

    @Override
    public ImFile getFile() {
        JSONObject headers = this.getTextBodyAsObj().getHeaders();
        Integer uploadType = headers.getInteger(FILE_TYPE_KEY);
        if (uploadType != null){
            if (uploadType ==0){
                //  0代表按照单文件解析方式取二进制内容解析成文件
                if (file == null) {
                    byte[] binBody = getFileBinary();
                    if (binBody != null && binBody.length > 0){
                        file = new ImFile(binBody, getFilename());
                        int partTotalNumber = getPartTotalNumber();
                        if (partTotalNumber > 1) {
                            file.setPart(true);
                            file.setPartTotalNumber(partTotalNumber);
                            file.setPartNumber(getPartNumber());
                            file.setPartStartIndex(getPartStartIndex());
                            file.setPartEndIndex(getPartEndIndex());
                        }
                    }
                }
            }else {
                // 多文件解析方式
                ImMultiFile multiFile = this.getMultiFile();
                if (multiFile != null && !multiFile.isEmpty()) {
                    file = multiFile.getFile(0);
                }
            }
        }
        return file;
    }

    @Override
    public Map<String, Object> getFileBinaryDesc() {
        return getTextBodyAsObj().getHeaders();
    }

    @Override
    public byte[] getFileBinary() {
        return getBinBodyAsBytes();
    }


    @Override
    public ImMultiFile getMultiFile() {
        if (multiFile == null) {
            JSONObject headers = this.getTextBodyAsObj().getHeaders();
            JSONArray filenames = headers.getObject(MULTI_FILENAMES_KEY,JSONArray.class);
            JSONArray fileLengths = headers.getObject(MULTI_FILE_LENS_KEY,JSONArray.class);
            if (filenames == null || filenames.isEmpty()) {
                return null;
            }
            byte[] binBody = this.getBinBodyAsBytes();
            if (binBody == null || binBody.length ==0){
                return null;
            }
            int pos = 0;
            List<ImFile> files = new ArrayList<>();
            for (int i = 0; i < fileLengths.size(); i++) {
                Integer len = fileLengths.getInteger(i);
                byte[] fileBytes = new byte[len];
                System.arraycopy(binBody, pos, fileBytes, 0, len);
                files.add(new ImFile(fileBytes, filenames.getString(i)));
                pos = pos + len ;
            }
            multiFile = new ImMultiFile(files);
        }
        return multiFile;
    }
}
