package io.appmetrica.analytics.impl;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt;
public final class Dd implements Comparator {
    @Override
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt.compareValues(((Bd) obj).f480a, ((Bd) obj2).f480a);
    }
}
