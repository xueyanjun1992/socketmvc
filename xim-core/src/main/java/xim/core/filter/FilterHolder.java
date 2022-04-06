package xim.core.filter;

import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;

public class FilterHolder {
    private final static LinkedList<IFilter> filters = new LinkedList<>();

    public static void add(IFilter filter){
        filters.addFirst(filter);
        filters.sort(Comparator.comparingInt(IFilter::order));
    }

    public static void addAll(Collection<IFilter> filter){
        filters.addAll(filter);
        filters.sort(Comparator.comparingInt(IFilter::order));
    }

    public static IFilter get(int index){
       return filters.get(index);
    }

    public static List<IFilter> getAllFilters(){
        return filters;
    }

}
