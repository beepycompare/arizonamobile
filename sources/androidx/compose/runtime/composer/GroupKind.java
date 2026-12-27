package androidx.compose.runtime.composer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0081@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000e\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0012\u0010\f\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\r\u0010\u000b\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/runtime/composer/GroupKind;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "isNode", "", "isNode-impl", "(I)Z", "isReusable", "isReusable-impl", "equals", "other", "hashCode", "toString", "", "Companion", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class GroupKind {
    public static final Companion Companion = new Companion(null);
    private static final int Group = m4528constructorimpl(0);
    private static final int Node = m4528constructorimpl(1);
    private static final int ReusableNode = m4528constructorimpl(2);
    private final int value;

    public static final GroupKind m4527boximpl(int i) {
        return new GroupKind(i);
    }

    private static int m4528constructorimpl(int i) {
        return i;
    }

    public static boolean m4529equalsimpl(int i, Object obj) {
        return (obj instanceof GroupKind) && i == ((GroupKind) obj).m4535unboximpl();
    }

    public static final boolean m4530equalsimpl0(int i, int i2) {
        return i == i2;
    }

    public static int m4531hashCodeimpl(int i) {
        return Integer.hashCode(i);
    }

    public static String m4534toStringimpl(int i) {
        return "GroupKind(value=" + i + ')';
    }

    public boolean equals(Object obj) {
        return m4529equalsimpl(this.value, obj);
    }

    public int hashCode() {
        return m4531hashCodeimpl(this.value);
    }

    public String toString() {
        return m4534toStringimpl(this.value);
    }

    public final int m4535unboximpl() {
        return this.value;
    }

    private GroupKind(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }

    public static final boolean m4532isNodeimpl(int i) {
        return i != Companion.m4536getGroup9udXigM();
    }

    public static final boolean m4533isReusableimpl(int i) {
        return i != Companion.m4537getNode9udXigM();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\t\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0013\u0010\u000b\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/runtime/composer/GroupKind$Companion;", "", "<init>", "()V", "Group", "Landroidx/compose/runtime/composer/GroupKind;", "getGroup-9udXigM", "()I", "I", "Node", "getNode-9udXigM", "ReusableNode", "getReusableNode-9udXigM", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final int m4536getGroup9udXigM() {
            return GroupKind.Group;
        }

        public final int m4537getNode9udXigM() {
            return GroupKind.Node;
        }

        public final int m4538getReusableNode9udXigM() {
            return GroupKind.ReusableNode;
        }
    }
}
