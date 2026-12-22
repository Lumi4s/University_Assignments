package io.github.lab10.unused;

// speculative generality - переусложнённая дженерик-фабрика, не нужная для двух таблиц
public abstract class AbstractGenericUniversalEntityWrapperFactory<T, K, R> {

    public abstract R wrapAndTransform(T entity, K key, boolean strictMode, int retryCount);

    public final R executeWithDefaults(T entity, K key) {
        return wrapAndTransform(entity, key, false, 0);
    }
}
