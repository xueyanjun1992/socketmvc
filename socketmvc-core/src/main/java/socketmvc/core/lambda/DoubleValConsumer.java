package socketmvc.core.lambda;

@FunctionalInterface
public interface DoubleValConsumer<V1,V2> {
    void accept(V1 v1,V2 v2);
}
