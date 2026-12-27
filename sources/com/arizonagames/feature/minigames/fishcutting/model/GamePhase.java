package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/GamePhase;", "", "<init>", "(Ljava/lang/String;I)V", "START", "BANNER", "PLAYING", "TRANSITION", "POURING", "EMPTY", "SUCCESS", "FAILURE", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GamePhase {
    private static final EnumEntries $ENTRIES;
    private static final GamePhase[] $VALUES;
    public static final GamePhase START = new GamePhase("START", 0);
    public static final GamePhase BANNER = new GamePhase("BANNER", 1);
    public static final GamePhase PLAYING = new GamePhase("PLAYING", 2);
    public static final GamePhase TRANSITION = new GamePhase("TRANSITION", 3);
    public static final GamePhase POURING = new GamePhase("POURING", 4);
    public static final GamePhase EMPTY = new GamePhase("EMPTY", 5);
    public static final GamePhase SUCCESS = new GamePhase("SUCCESS", 6);
    public static final GamePhase FAILURE = new GamePhase("FAILURE", 7);

    private static final GamePhase[] $values() {
        return new GamePhase[]{START, BANNER, PLAYING, TRANSITION, POURING, EMPTY, SUCCESS, FAILURE};
    }

    public static EnumEntries<GamePhase> getEntries() {
        return $ENTRIES;
    }

    public static GamePhase valueOf(String str) {
        return (GamePhase) Enum.valueOf(GamePhase.class, str);
    }

    public static GamePhase[] values() {
        return (GamePhase[]) $VALUES.clone();
    }

    static {
        GamePhase[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private GamePhase(String str, int i) {
    }
}
