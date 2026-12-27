package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;
@ElementTypesAreNonnullByDefault
public interface ListMultimap<K, V> extends Multimap<K, V> {
    @Override
    Map<K, Collection<V>> asMap();

    @Override
    boolean equals(@CheckForNull Object obj);

    @Override
    List<V> get(@ParametricNullness K key);

    @Override
    List<V> removeAll(@CheckForNull Object key);

    @Override
    List<V> replaceValues(@ParametricNullness K key, Iterable<? extends V> values);

    @Override
    default Collection get(@ParametricNullness Object key) {
        return get((ListMultimap<K, V>) key);
    }

    @Override
    default Collection replaceValues(@ParametricNullness Object key, Iterable values) {
        return replaceValues((ListMultimap<K, V>) key, values);
    }
}
