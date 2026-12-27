package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/ObstacleType;", "", "<init>", "(Ljava/lang/String;I)V", "HOOK", "ICE", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ObstacleType {
    private static final EnumEntries $ENTRIES;
    private static final ObstacleType[] $VALUES;
    public static final ObstacleType HOOK = new ObstacleType("HOOK", 0);
    public static final ObstacleType ICE = new ObstacleType("ICE", 1);

    private static final ObstacleType[] $values() {
        return new ObstacleType[]{HOOK, ICE};
    }

    public static EnumEntries<ObstacleType> getEntries() {
        return $ENTRIES;
    }

    public static ObstacleType valueOf(String str) {
        return (ObstacleType) Enum.valueOf(ObstacleType.class, str);
    }

    public static ObstacleType[] values() {
        return (ObstacleType[]) $VALUES.clone();
    }

    static {
        ObstacleType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private ObstacleType(String str, int i) {
    }
}
