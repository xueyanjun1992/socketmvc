package xim.core.packets.biz;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ImMultiFile implements Iterable<ImFile>,Serializable {

    private final List<ImFile> files;

    public ImMultiFile(byte[][] bytes) {
        int nameIndex = 0;
        files = new ArrayList<>(bytes.length);
        for (byte[] aBytes : bytes) {
            files.add(new ImFile(aBytes,"unknown-"+(++nameIndex)));
        }
    }

    public ImMultiFile(List<ImFile> files) {
        this.files = files;
    }


    public List<ImFile> getFiles(){
        return files;
    }

    public ImFile getFile(int index){
        return files.get(0);
    }

    public boolean isEmpty(){
        return files == null || files.isEmpty();
    }

    public int getNumOfFiles(){
        return files != null ? files.size() :0;
    }


    /**
     * Returns an iterator over elements of type {@code T}.
     * @return an Iterator.
     */
    @Override
    public Iterator<ImFile> iterator() {
        return files.iterator();
    }
}
