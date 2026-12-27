package androidx.compose.foundation.text;

import android.os.Build;
import androidx.compose.foundation.R;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0081@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u00020\u0003HÖ\u0081\u0004¢\u0006\u0004\b\u000e\u0010\u0005J\u0011\u0010\u000f\u001a\u00020\u0010HÖ\u0081\u0004¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/ContextMenuStrings;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class ContextMenuStrings {
    public static final Companion Companion = new Companion(null);
    private final int value;

    public static final ContextMenuStrings m1523boximpl(int i) {
        return new ContextMenuStrings(i);
    }

    public static int m1524constructorimpl(int i) {
        return i;
    }

    public static boolean m1525equalsimpl(int i, Object obj) {
        return (obj instanceof ContextMenuStrings) && i == ((ContextMenuStrings) obj).m1529unboximpl();
    }

    public static final boolean m1526equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static int m1527hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public static String m1528toStringimpl(int i) {
        return "ContextMenuStrings(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m1525equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m1527hashCodeimpl(this.value);
    }

    public String toString() {
        return m1528toStringimpl(this.value);
    }

    public final int m1529unboximpl() {
        return this.value;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0011\u0010\f\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0011\u0010\u000e\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Landroidx/compose/foundation/text/ContextMenuStrings$Companion;", "", "<init>", "()V", "Cut", "Landroidx/compose/foundation/text/ContextMenuStrings;", "getCut-9Hzcbyc", "()I", "Copy", "getCopy-9Hzcbyc", "Paste", "getPaste-9Hzcbyc", "SelectAll", "getSelectAll-9Hzcbyc", "Autofill", "getAutofill-9Hzcbyc", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int m1532getCut9Hzcbyc() {
            return ContextMenuStrings.m1524constructorimpl(17039363);
        }

        public final int m1531getCopy9Hzcbyc() {
            return ContextMenuStrings.m1524constructorimpl(17039361);
        }

        public final int m1533getPaste9Hzcbyc() {
            return ContextMenuStrings.m1524constructorimpl(17039371);
        }

        public final int m1534getSelectAll9Hzcbyc() {
            return ContextMenuStrings.m1524constructorimpl(17039373);
        }

        public final int m1530getAutofill9Hzcbyc() {
            return ContextMenuStrings.m1524constructorimpl(Build.VERSION.SDK_INT <= 26 ? R.string.androidx_compose_foundation_autofill : 17039386);
        }
    }

    private ContextMenuStrings(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
