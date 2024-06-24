package socketmvc.core.packets.biz;

import socketmvc.core.lambda.WrapExceptionSupplier;

import java.io.*;

public class SockFile implements Serializable, Comparable<SockFile> {

    private String fileName;
    private byte[] bytes;
    private InputStream in;
    private final int size;
    /*isPart标识是否是大文件的一部分*/
    private boolean isPart = Boolean.FALSE;
    /*当isPart标识值等于true的时候，该字段有值，partTotalNumber标识大文件共有多少个部分*/
    private Integer partTotalNumber;
    /*当isPart标识值等于true的时候，该字段有值，partNumber标识当前部分在大文件中的编号*/
    private Integer partNumber;
    /*当isPart标识值等于true的时候，该字段有值，partStartIndex标识当前部分在大文件中的字节数范围起始索引*/
    private Integer partStartIndex;
    /*当isPart标识值等于true的时候，该字段有值，partEndIndex标识当前部分在大文件中的字节数范围结束索引*/
    private Integer partEndIndex;


    public SockFile(byte[] bytes, String fileName) {
        this.bytes = bytes;
        this.fileName = fileName;
        this.size = bytes.length;
    }

    public SockFile(File file){
        this.fileName = file.getName();
        this.in = WrapExceptionSupplier.handleAsCheckedException(()->new FileInputStream(file));
        this.size = (int) file.length();
    }

    public SockFile(InputStream inputStream, String fileName) {
        this.in = inputStream;
        this.fileName = fileName;
        this.size = WrapExceptionSupplier.handleAsCheckedException(inputStream::available);
    }


    public void transferTo(File to) {
        FileOutputStream outputStream = WrapExceptionSupplier.handleAsCheckedException(()->new FileOutputStream(to));
        transferTo(outputStream);
    }

    public void transferTo(OutputStream toStream){
        InputStream inputStream = getInputStream();
        WrapExceptionSupplier.handleAsCheckedException(()->inputStream.transferTo(toStream));
    }


    public InputStream getInputStream(){
        if (in == null){
            in = new ByteArrayInputStream(bytes);
        }
        return in;
    }

    public byte[] getBytes(){
        if (bytes == null && in != null){
            bytes =  WrapExceptionSupplier.handleAsCheckedException(()-> in.readAllBytes());
        }
        return bytes;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public int getSize() {
        return size;
    }

    public boolean isPart() {
        return isPart;
    }

    public void setPart(boolean part) {
        isPart = part;
    }

    public Integer getPartTotalNumber() {
        return partTotalNumber;
    }

    public void setPartTotalNumber(Integer partTotalNumber) {
        this.partTotalNumber = partTotalNumber;
    }

    public Integer getPartNumber() {
        return partNumber;
    }

    public void setPartNumber(Integer partNumber) {
        this.partNumber = partNumber;
    }

    public Integer getPartStartIndex() {
        return partStartIndex;
    }

    public void setPartStartIndex(Integer partStartIndex) {
        this.partStartIndex = partStartIndex;
    }

    public Integer getPartEndIndex() {
        return partEndIndex;
    }

    public void setPartEndIndex(Integer partEndIndex) {
        this.partEndIndex = partEndIndex;
    }

    /**
     * 实现compareTo是为了可以使用jdk提供的排序功能
     * 默认使用文件体积进行比较
     * @param o 另一个文件
     * @return 0代表相等，1代表大于，-1代表小于
     */
    @Override
    public int compareTo(SockFile o) {
        return Integer.compare(this.getSize(),o.getSize());
    }

}
