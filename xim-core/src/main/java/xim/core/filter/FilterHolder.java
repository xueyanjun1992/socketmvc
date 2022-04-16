package xim.core.filter;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class FilterHolder {
    private final LinkedList<IFilter> filters = new LinkedList<>();

    public void add(IFilter filter){
        filters.addFirst(filter);
        filters.sort(Comparator.comparingInt(IFilter::order));
    }

    public void addAll(Collection<IFilter> filter){
        filters.addAll(filter);
        filters.sort(Comparator.comparingInt(IFilter::order));
    }

    public IFilter get(int index){
       return filters.get(index);
    }

    public List<IFilter> getAllFilters(){
        return filters;
    }

}
