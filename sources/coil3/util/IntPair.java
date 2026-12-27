package coil3.util;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\tJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\f\u0010\u000b\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0013"}, d2 = {"Lcoil3/util/IntPair;", "", "value", "", "constructor-impl", "(J)J", "first", "", "second", "(II)J", "getFirst-impl", "(J)I", "getSecond-impl", "equals", "", "other", "hashCode", "toString", "", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@JvmInline
public final class IntPair {
    private final long value;

    public static final IntPair m9284boximpl(long j) {
        return new IntPair(j);
    }

    private static long m9286constructorimpl(long j) {
        return j;
    }

    public static boolean m9287equalsimpl(long j, Object obj) {
        return (obj instanceof IntPair) && j == ((IntPair) obj).m9293unboximpl();
    }

    public static final boolean m9288equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static final int m9289getFirstimpl(long j) {
        return (int) (j >> 32);
    }

    public static final int m9290getSecondimpl(long j) {
        return (int) (j & 4294967295L);
    }

    public static int m9291hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    public static String m9292toStringimpl(long j) {
        return "IntPair(value=" + j + ')';
    }

    public boolean equals(Object obj) {
        return m9287equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m9291hashCodeimpl(this.value);
    }

    public String toString() {
        return m9292toStringimpl(this.value);
    }

    public final long m9293unboximpl() {
        return this.value;
    }

    private IntPair(long j) {
        this.value = j;
    }

    public static long m9285constructorimpl(int i, int i2) {
        return m9286constructorimpl((i2 & 4294967295L) | (i << 32));
    }
}
