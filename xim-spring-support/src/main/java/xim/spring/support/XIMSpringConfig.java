package xim.spring.support;

import xim.core.codec.IPacketCodec;
import xim.core.config.XIMConfig;
import xim.core.filter.IFilter;
import java.util.Collection;


public interface XIMSpringConfig extends XIMConfig.IpConfig {

    /**
     * 获取过滤器
     * @return Filters
     */
    Collection<IFilter> getFilters();

    /**
     * 获取数据包编解码器
     * @return Codecs
     */
    Collection<IPacketCodec> getPacketCodecs();

}
