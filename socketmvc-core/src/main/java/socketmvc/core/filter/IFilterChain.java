package socketmvc.core.filter;

import socketmvc.core.context.IContext;

public interface IFilterChain {
    void doFilter(IContext context, Object other);
}
