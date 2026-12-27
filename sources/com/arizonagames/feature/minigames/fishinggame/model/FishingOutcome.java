package com.arizonagames.feature.minigames.fishinggame.model;

import com.arizonagames.feature.minigames.fishinggame.FishingGameProtocol;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingOutcome;", "", "protocolValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getProtocolValue", "()Ljava/lang/String;", "WIN", "LINE", "ESCAPE", "BITE", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingOutcome {
    private static final EnumEntries $ENTRIES;
    private static final FishingOutcome[] $VALUES;
    private final String protocolValue;
    public static final FishingOutcome WIN = new FishingOutcome("WIN", 0, "win");
    public static final FishingOutcome LINE = new FishingOutcome("LINE", 1, FishingGameProtocol.RESULT_LINE);
    public static final FishingOutcome ESCAPE = new FishingOutcome("ESCAPE", 2, FishingGameProtocol.RESULT_ESCAPE);
    public static final FishingOutcome BITE = new FishingOutcome("BITE", 3, FishingGameProtocol.RESULT_BITE);

    private static final FishingOutcome[] $values() {
        return new FishingOutcome[]{WIN, LINE, ESCAPE, BITE};
    }

    public static EnumEntries<FishingOutcome> getEntries() {
        return $ENTRIES;
    }

    public static FishingOutcome valueOf(String str) {
        return (FishingOutcome) Enum.valueOf(FishingOutcome.class, str);
    }

    public static FishingOutcome[] values() {
        return (FishingOutcome[]) $VALUES.clone();
    }

    private FishingOutcome(String str, int i, String str2) {
        this.protocolValue = str2;
    }

    public final String getProtocolValue() {
        return this.protocolValue;
    }

    static {
        FishingOutcome[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
