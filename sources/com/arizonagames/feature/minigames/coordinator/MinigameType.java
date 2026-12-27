package com.arizonagames.feature.minigames.coordinator;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/coordinator/MinigameType;", "", "<init>", "(Ljava/lang/String;I)V", "wireConnectionGame", "sequenceMemoryGame", "matchThreeGame", "itemsSortGame", "shulteGame", "coordinator"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MinigameType {
    private static final EnumEntries $ENTRIES;
    private static final MinigameType[] $VALUES;
    public static final MinigameType wireConnectionGame = new MinigameType("wireConnectionGame", 0);
    public static final MinigameType sequenceMemoryGame = new MinigameType("sequenceMemoryGame", 1);
    public static final MinigameType matchThreeGame = new MinigameType("matchThreeGame", 2);
    public static final MinigameType itemsSortGame = new MinigameType("itemsSortGame", 3);
    public static final MinigameType shulteGame = new MinigameType("shulteGame", 4);

    private static final MinigameType[] $values() {
        return new MinigameType[]{wireConnectionGame, sequenceMemoryGame, matchThreeGame, itemsSortGame, shulteGame};
    }

    public static EnumEntries<MinigameType> getEntries() {
        return $ENTRIES;
    }

    public static MinigameType valueOf(String str) {
        return (MinigameType) Enum.valueOf(MinigameType.class, str);
    }

    public static MinigameType[] values() {
        return (MinigameType[]) $VALUES.clone();
    }

    private MinigameType(String str, int i) {
    }

    static {
        MinigameType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
