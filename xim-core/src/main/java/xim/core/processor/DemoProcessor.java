package xim.core.processor;

import xim.core.context.IContext;
import xim.core.packets.biz.ImMultiFile;
import xim.core.processor.annotation.ImCommand;
import xim.core.processor.annotation.ImProcessor;
import xim.core.processor.annotation.ImResponse;
import xim.core.processor.annotation.ImParam;

import java.io.File;
import java.util.HashMap;
import java.util.List;

@ImProcessor
public class DemoProcessor implements IBaseProcessor {


    @ImResponse(returnName = "dd")
    @ImCommand("/chat/p1")
    public int p1(
            @ImParam("age")
            Integer a,
            @ImParam("name")
            String b,
            @ImParam("money")
            Double c,
            @ImParam("friends")
            List<String> d,
            @ImParam("cars")
                    int e,
            IContext context){
        context.bindUser("123");
//        HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
//        objectObjectHashMap.put("hah","我是结果");
//        objectObjectHashMap.put("thread",Thread.currentThread().getName());
//        this.response(objectObjectHashMap);
        return 1;
    }

    @ImCommand("/chat/p2")
    public int p2(
            @ImParam("age")
                    Integer a,
            IContext context){
        context.bindUser("456");
                HashMap<Object, Object> objectObjectHashMap = new HashMap<>();
        objectObjectHashMap.put("hah","我是tcp");
        objectObjectHashMap.put("thread",Thread.currentThread().getName());
        this.sendToUser("123",objectObjectHashMap);
        return 2;
    }


    @ImResponse(returnName = "俺是大赛第")
    @ImCommand("/chat/getImg")
    public  File getImg(){
        return new File("/home/xue/桌面/shuma.jpg");
    }

    @ImCommand("/chat/sendImg")
    public ImMultiFile sendImg(ImMultiFile file){
        return file;
    }
}
