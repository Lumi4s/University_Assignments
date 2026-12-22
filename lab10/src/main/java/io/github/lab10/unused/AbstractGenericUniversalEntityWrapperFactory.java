package io.github.lab10.unused;

/**
 * АНТИПАТТЕРН #7: Overengineering / Speculative Generality (Избыточное проектирование / Спекулятивная обобщённость).
 * Почему плохо: для лабораторной работы с двумя простыми таблицами создаётся вычурная дженерик-фабрика
 * с тремя параметрами типа, которая абсолютно не нужна и только усложняет архитектуру.
 */
public abstract class AbstractGenericUniversalEntityWrapperFactory<T, K, R> {

    public abstract R wrapAndTransform(T entity, K key, boolean strictMode, int retryCount);

    public final R executeWithDefaults(T entity, K key) {
        return wrapAndTransform(entity, key, false, 0);
    }
}
