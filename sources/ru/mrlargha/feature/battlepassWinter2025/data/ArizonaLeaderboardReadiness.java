package ru.mrlargha.feature.battlepassWinter2025.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lru/mrlargha/feature/battlepassWinter2025/data/ArizonaLeaderboardReadiness;", "", "<init>", "(Ljava/lang/String;I)V", "IDLE", "WAITING_FOR_SESSION", "WAITING_FOR_SEASON", "LOADING", "READY", "EMPTY", "ERROR", "battle-pass"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArizonaLeaderboardReadiness {
    private static final EnumEntries $ENTRIES;
    private static final ArizonaLeaderboardReadiness[] $VALUES;
    public static final ArizonaLeaderboardReadiness IDLE = new ArizonaLeaderboardReadiness("IDLE", 0);
    public static final ArizonaLeaderboardReadiness WAITING_FOR_SESSION = new ArizonaLeaderboardReadiness("WAITING_FOR_SESSION", 1);
    public static final ArizonaLeaderboardReadiness WAITING_FOR_SEASON = new ArizonaLeaderboardReadiness("WAITING_FOR_SEASON", 2);
    public static final ArizonaLeaderboardReadiness LOADING = new ArizonaLeaderboardReadiness("LOADING", 3);
    public static final ArizonaLeaderboardReadiness READY = new ArizonaLeaderboardReadiness("READY", 4);
    public static final ArizonaLeaderboardReadiness EMPTY = new ArizonaLeaderboardReadiness("EMPTY", 5);
    public static final ArizonaLeaderboardReadiness ERROR = new ArizonaLeaderboardReadiness("ERROR", 6);

    private static final ArizonaLeaderboardReadiness[] $values() {
        return new ArizonaLeaderboardReadiness[]{IDLE, WAITING_FOR_SESSION, WAITING_FOR_SEASON, LOADING, READY, EMPTY, ERROR};
    }

    public static EnumEntries<ArizonaLeaderboardReadiness> getEntries() {
        return $ENTRIES;
    }

    public static ArizonaLeaderboardReadiness valueOf(String str) {
        return (ArizonaLeaderboardReadiness) Enum.valueOf(ArizonaLeaderboardReadiness.class, str);
    }

    public static ArizonaLeaderboardReadiness[] values() {
        return (ArizonaLeaderboardReadiness[]) $VALUES.clone();
    }

    private ArizonaLeaderboardReadiness(String str, int i) {
    }

    static {
        ArizonaLeaderboardReadiness[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
