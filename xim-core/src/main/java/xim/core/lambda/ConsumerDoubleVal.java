package xim.core.lambda;

@FunctionalInterface
public interface ConsumerDoubleVal<V1,V2> {
    void accept(V1 v1,V2 v2);
}
