package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/CutEventType;", "", "<init>", "(Ljava/lang/String;I)V", "CUT", "PERFECT", "FILM", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CutEventType {
    private static final EnumEntries $ENTRIES;
    private static final CutEventType[] $VALUES;
    public static final CutEventType CUT = new CutEventType("CUT", 0);
    public static final CutEventType PERFECT = new CutEventType("PERFECT", 1);
    public static final CutEventType FILM = new CutEventType("FILM", 2);

    private static final CutEventType[] $values() {
        return new CutEventType[]{CUT, PERFECT, FILM};
    }

    public static EnumEntries<CutEventType> getEntries() {
        return $ENTRIES;
    }

    public static CutEventType valueOf(String str) {
        return (CutEventType) Enum.valueOf(CutEventType.class, str);
    }

    public static CutEventType[] values() {
        return (CutEventType[]) $VALUES.clone();
    }

    static {
        CutEventType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private CutEventType(String str, int i) {
    }
}
