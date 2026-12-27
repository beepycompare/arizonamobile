package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;
@ElementTypesAreNonnullByDefault
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    @Override
    public Object max(Iterable iterable) {
        return max((Iterable<Comparable>) iterable);
    }

    @Override
    public Object max(Iterator iterator) {
        return max((Iterator<Comparable>) iterator);
    }

    @Override
    public Object min(Iterable iterable) {
        return min((Iterable<Comparable>) iterable);
    }

    @Override
    public Object min(Iterator iterator) {
        return min((Iterator<Comparable>) iterator);
    }

    @Override
    public int compare(Comparable<?> left, Comparable<?> right) {
        Preconditions.checkNotNull(left);
        if (left == right) {
            return 0;
        }
        return right.compareTo(left);
    }

    @Override
    public <S extends Comparable<?>> Ordering<S> reverse() {
        return Ordering.natural();
    }

    @Override
    public <E extends Comparable<?>> E min(E a2, E b) {
        return (E) NaturalOrdering.INSTANCE.max(a2, b);
    }

    @Override
    public <E extends Comparable<?>> E min(E a2, E b, E c, E... rest) {
        return (E) NaturalOrdering.INSTANCE.max(a2, b, c, rest);
    }

    @Override
    public <E extends Comparable<?>> E min(Iterator<E> iterator) {
        return (E) NaturalOrdering.INSTANCE.max(iterator);
    }

    @Override
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }

    @Override
    public <E extends Comparable<?>> E max(E a2, E b) {
        return (E) NaturalOrdering.INSTANCE.min(a2, b);
    }

    @Override
    public <E extends Comparable<?>> E max(E a2, E b, E c, E... rest) {
        return (E) NaturalOrdering.INSTANCE.min(a2, b, c, rest);
    }

    @Override
    public <E extends Comparable<?>> E max(Iterator<E> iterator) {
        return (E) NaturalOrdering.INSTANCE.min(iterator);
    }

    @Override
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    private ReverseNaturalOrdering() {
    }
}
