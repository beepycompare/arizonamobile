package com.arizonagames.feature.minigames.fishinggame.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingColor;", "", "<init>", "(Ljava/lang/String;I)V", "GREEN", "YELLOW", "BLUE", "RED", "MUTED", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingColor {
    private static final EnumEntries $ENTRIES;
    private static final FishingColor[] $VALUES;
    public static final FishingColor GREEN = new FishingColor("GREEN", 0);
    public static final FishingColor YELLOW = new FishingColor("YELLOW", 1);
    public static final FishingColor BLUE = new FishingColor("BLUE", 2);
    public static final FishingColor RED = new FishingColor("RED", 3);
    public static final FishingColor MUTED = new FishingColor("MUTED", 4);

    private static final FishingColor[] $values() {
        return new FishingColor[]{GREEN, YELLOW, BLUE, RED, MUTED};
    }

    public static EnumEntries<FishingColor> getEntries() {
        return $ENTRIES;
    }

    public static FishingColor valueOf(String str) {
        return (FishingColor) Enum.valueOf(FishingColor.class, str);
    }

    public static FishingColor[] values() {
        return (FishingColor[]) $VALUES.clone();
    }

    static {
        FishingColor[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FishingColor(String str, int i) {
    }
}
