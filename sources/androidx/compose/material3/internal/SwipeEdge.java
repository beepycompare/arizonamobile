package androidx.compose.material3.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/material3/internal/SwipeEdge;", "", "<init>", "(Ljava/lang/String;I)V", "Left", "Right", "None", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SwipeEdge {
    private static final EnumEntries $ENTRIES;
    private static final SwipeEdge[] $VALUES;
    public static final SwipeEdge Left = new SwipeEdge("Left", 0);
    public static final SwipeEdge Right = new SwipeEdge("Right", 1);
    public static final SwipeEdge None = new SwipeEdge("None", 2);

    private static final SwipeEdge[] $values() {
        return new SwipeEdge[]{Left, Right, None};
    }

    public static EnumEntries<SwipeEdge> getEntries() {
        return $ENTRIES;
    }

    private SwipeEdge(String str, int i) {
    }

    static {
        SwipeEdge[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static SwipeEdge valueOf(String str) {
        return (SwipeEdge) Enum.valueOf(SwipeEdge.class, str);
    }

    public static SwipeEdge[] values() {
        return (SwipeEdge[]) $VALUES.clone();
    }
}
