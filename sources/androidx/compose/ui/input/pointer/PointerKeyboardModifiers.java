package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087@\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0014\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u000b\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\f\u001a\u00020\rHÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004X\u0080\u0004¢\u0006\u0004\n\u0002\u0010\u0007\u0088\u0001\u0002\u0092\u0001\u00060\u0003j\u0002`\u0004¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerKeyboardModifiers;", "", "packedValue", "", "Landroidx/compose/ui/input/pointer/NativePointerKeyboardModifiers;", "constructor-impl", "(I)I", "I", "equals", "", "other", "hashCode", "toString", "", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class PointerKeyboardModifiers {
    private final int packedValue;

    public static final PointerKeyboardModifiers m6748boximpl(int i) {
        return new PointerKeyboardModifiers(i);
    }

    public static int m6749constructorimpl(int i) {
        return i;
    }

    public static boolean m6750equalsimpl(int i, Object obj) {
        return (obj instanceof PointerKeyboardModifiers) && i == ((PointerKeyboardModifiers) obj).m6754unboximpl();
    }

    public static final boolean m6751equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static int m6752hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public static String m6753toStringimpl(int i) {
        return "PointerKeyboardModifiers(packedValue=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m6750equalsimpl(this.packedValue, obj);
    }

    public int hashCode() {
        return m6752hashCodeimpl(this.packedValue);
    }

    public String toString() {
        return m6753toStringimpl(this.packedValue);
    }

    public final int m6754unboximpl() {
        return this.packedValue;
    }

    private PointerKeyboardModifiers(int i) {
        this.packedValue = i;
    }
}
