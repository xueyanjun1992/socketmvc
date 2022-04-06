package xim.core.filter;

import xim.core.context.IContext;
import xim.core.context.ImChannelContext;

public interface IFilterChain {
    void doFilter(IContext context, Object other);
}
