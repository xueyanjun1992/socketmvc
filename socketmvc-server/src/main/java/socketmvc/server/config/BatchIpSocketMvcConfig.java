package socketmvc.server.config;

import socketmvc.core.config.SocketMvcConfig;

import java.util.List;
import java.util.MissingResourceException;

public abstract class BatchIpSocketMvcConfig implements SocketMvcConfig {

    public abstract List<? extends IpConfig> getIpConfigs();


    @Override
    public IpConfig getIpConfig(){
        throw new RuntimeException("模糊的调用,批量配置对象无法为您准确找到要返回哪个配置项,请调用getIpConfigs");
    }
}
