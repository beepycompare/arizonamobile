package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardError;", "", "<init>", "(Ljava/lang/String;I)V", "ACCESS_DENIED", "INVALID_QUERY", "NOT_READY", "SERVER", "NETWORK", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaLeaderboardError {
    private static final EnumEntries $ENTRIES;
    private static final ArizonaLeaderboardError[] $VALUES;
    public static final ArizonaLeaderboardError ACCESS_DENIED = new ArizonaLeaderboardError("ACCESS_DENIED", 0);
    public static final ArizonaLeaderboardError INVALID_QUERY = new ArizonaLeaderboardError("INVALID_QUERY", 1);
    public static final ArizonaLeaderboardError NOT_READY = new ArizonaLeaderboardError("NOT_READY", 2);
    public static final ArizonaLeaderboardError SERVER = new ArizonaLeaderboardError("SERVER", 3);
    public static final ArizonaLeaderboardError NETWORK = new ArizonaLeaderboardError("NETWORK", 4);

    private static final ArizonaLeaderboardError[] $values() {
        return new ArizonaLeaderboardError[]{ACCESS_DENIED, INVALID_QUERY, NOT_READY, SERVER, NETWORK};
    }

    public static EnumEntries<ArizonaLeaderboardError> getEntries() {
        return $ENTRIES;
    }

    public static ArizonaLeaderboardError valueOf(String str) {
        return (ArizonaLeaderboardError) Enum.valueOf(ArizonaLeaderboardError.class, str);
    }

    public static ArizonaLeaderboardError[] values() {
        return (ArizonaLeaderboardError[]) $VALUES.clone();
    }

    private ArizonaLeaderboardError(String str, int i) {
    }

    static {
        ArizonaLeaderboardError[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
