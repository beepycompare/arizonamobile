package com.google.common.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.Set;
import java.util.SortedSet;
import javax.annotation.CheckForNull;
@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSetMultimap<K, V> extends ForwardingSetMultimap<K, V> implements SortedSetMultimap<K, V> {
    @Override
    public abstract SortedSetMultimap<K, V> delegate();

    @Override
    public Collection get(@ParametricNullness Object key) {
        return get((ForwardingSortedSetMultimap<K, V>) key);
    }

    @Override
    public Set get(@ParametricNullness Object key) {
        return get((ForwardingSortedSetMultimap<K, V>) key);
    }

    @Override
    public Collection replaceValues(@ParametricNullness Object key, Iterable values) {
        return replaceValues((ForwardingSortedSetMultimap<K, V>) key, values);
    }

    @Override
    public Set replaceValues(@ParametricNullness Object key, Iterable values) {
        return replaceValues((ForwardingSortedSetMultimap<K, V>) key, values);
    }

    protected ForwardingSortedSetMultimap() {
    }

    @Override
    public SortedSet<V> get(@ParametricNullness K key) {
        return delegate().get((SortedSetMultimap<K, V>) key);
    }

    @Override
    public SortedSet<V> removeAll(@CheckForNull Object key) {
        return delegate().removeAll(key);
    }

    @Override
    public SortedSet<V> replaceValues(@ParametricNullness K key, Iterable<? extends V> values) {
        return delegate().replaceValues((SortedSetMultimap<K, V>) key, (Iterable) values);
    }

    @Override
    @CheckForNull
    public Comparator<? super V> valueComparator() {
        return delegate().valueComparator();
    }
}
