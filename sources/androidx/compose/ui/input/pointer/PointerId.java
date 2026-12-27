package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\fHÖ\u0081\u0004J\n\u0010\r\u001a\u00020\u000eHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerId;", "", "value", "", "constructor-impl", "(J)J", "getValue", "()J", "equals", "", "other", "hashCode", "", "toString", "", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class PointerId {
    private final long value;

    public static final PointerId m6661boximpl(long j) {
        return new PointerId(j);
    }

    public static long m6662constructorimpl(long j) {
        return j;
    }

    public static boolean m6663equalsimpl(long j, Object obj) {
        return (obj instanceof PointerId) && j == ((PointerId) obj).m6667unboximpl();
    }

    public static final boolean m6664equalsimpl0(long j, long j2) {
        return j == j2;
    }

    public static int m6665hashCodeimpl(long j) {
        return Long.hashCode(j);
    }

    public static String m6666toStringimpl(long j) {
        return "PointerId(value=" + j + ')';
    }

    public boolean equals(Object obj) {
        return m6663equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m6665hashCodeimpl(this.value);
    }

    public String toString() {
        return m6666toStringimpl(this.value);
    }

    public final long m6667unboximpl() {
        return this.value;
    }

    private PointerId(long j) {
        this.value = j;
    }

    public final long getValue() {
        return this.value;
    }
}
