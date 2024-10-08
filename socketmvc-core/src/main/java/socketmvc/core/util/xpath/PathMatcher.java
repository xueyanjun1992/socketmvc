package socketmvc.core.util.xpath;

/**
 * 路径匹配器
 * @author xueyanjun
 */
public interface PathMatcher {

    /**
     *  字符串与通配符进行比较
     * @param path 路径字符串
     * @param wildcard 匹配符/通配符
     * @return 匹配结果 true 代表匹配成功
     */
    boolean match(String path,String wildcard);

}
