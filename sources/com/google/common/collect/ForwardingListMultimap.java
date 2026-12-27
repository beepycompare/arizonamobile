package com.google.common.collect;

import java.util.Collection;
import java.util.List;
import javax.annotation.CheckForNull;
@ElementTypesAreNonnullByDefault
public abstract class ForwardingListMultimap<K, V> extends ForwardingMultimap<K, V> implements ListMultimap<K, V> {
    @Override
    public abstract ListMultimap<K, V> delegate();

    @Override
    public Collection get(@ParametricNullness Object key) {
        return get((ForwardingListMultimap<K, V>) key);
    }

    @Override
    public Collection replaceValues(@ParametricNullness Object key, Iterable values) {
        return replaceValues((ForwardingListMultimap<K, V>) key, values);
    }

    protected ForwardingListMultimap() {
    }

    @Override
    public List<V> get(@ParametricNullness K key) {
        return delegate().get((ListMultimap<K, V>) key);
    }

    @Override
    public List<V> removeAll(@CheckForNull Object key) {
        return delegate().removeAll(key);
    }

    @Override
    public List<V> replaceValues(@ParametricNullness K key, Iterable<? extends V> values) {
        return delegate().replaceValues((ListMultimap<K, V>) key, (Iterable) values);
    }
}
