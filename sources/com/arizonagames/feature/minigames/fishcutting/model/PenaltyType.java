package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/PenaltyType;", "", "amount", "", "<init>", "(Ljava/lang/String;II)V", "getAmount", "()I", "OBSTACLE", "DROPPED_FISH", "MISSED_SLASH", "CROOKED_CUT", "BILE", "SLIPPED_KNIFE", "CUT_SAC", "TORN_SAC", "CROOKED_BELLY", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class PenaltyType {
    private static final EnumEntries $ENTRIES;
    private static final PenaltyType[] $VALUES;
    private final int amount;
    public static final PenaltyType OBSTACLE = new PenaltyType("OBSTACLE", 0, 20);
    public static final PenaltyType DROPPED_FISH = new PenaltyType("DROPPED_FISH", 1, 6);
    public static final PenaltyType MISSED_SLASH = new PenaltyType("MISSED_SLASH", 2, 3);
    public static final PenaltyType CROOKED_CUT = new PenaltyType("CROOKED_CUT", 3, 4);
    public static final PenaltyType BILE = new PenaltyType("BILE", 4, 25);
    public static final PenaltyType SLIPPED_KNIFE = new PenaltyType("SLIPPED_KNIFE", 5, 6);
    public static final PenaltyType CUT_SAC = new PenaltyType("CUT_SAC", 6, 20);
    public static final PenaltyType TORN_SAC = new PenaltyType("TORN_SAC", 7, 25);
    public static final PenaltyType CROOKED_BELLY = new PenaltyType("CROOKED_BELLY", 8, 15);

    private static final PenaltyType[] $values() {
        return new PenaltyType[]{OBSTACLE, DROPPED_FISH, MISSED_SLASH, CROOKED_CUT, BILE, SLIPPED_KNIFE, CUT_SAC, TORN_SAC, CROOKED_BELLY};
    }

    public static EnumEntries<PenaltyType> getEntries() {
        return $ENTRIES;
    }

    public static PenaltyType valueOf(String str) {
        return (PenaltyType) Enum.valueOf(PenaltyType.class, str);
    }

    public static PenaltyType[] values() {
        return (PenaltyType[]) $VALUES.clone();
    }

    private PenaltyType(String str, int i, int i2) {
        this.amount = i2;
    }

    public final int getAmount() {
        return this.amount;
    }

    static {
        PenaltyType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
