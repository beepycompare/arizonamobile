package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FishStage;", "", "number", "", "<init>", "(Ljava/lang/String;II)V", "getNumber", "()I", "HEAD", "BELLY", "ROE", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishStage {
    private static final EnumEntries $ENTRIES;
    private static final FishStage[] $VALUES;
    private final int number;
    public static final FishStage HEAD = new FishStage("HEAD", 0, 1);
    public static final FishStage BELLY = new FishStage("BELLY", 1, 2);
    public static final FishStage ROE = new FishStage("ROE", 2, 3);

    private static final FishStage[] $values() {
        return new FishStage[]{HEAD, BELLY, ROE};
    }

    public static EnumEntries<FishStage> getEntries() {
        return $ENTRIES;
    }

    public static FishStage valueOf(String str) {
        return (FishStage) Enum.valueOf(FishStage.class, str);
    }

    public static FishStage[] values() {
        return (FishStage[]) $VALUES.clone();
    }

    private FishStage(String str, int i, int i2) {
        this.number = i2;
    }

    public final int getNumber() {
        return this.number;
    }

    static {
        FishStage[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
