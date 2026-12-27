package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FailureReason;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "QUALITY", "FRESHNESS", "CLOSED", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FailureReason {
    private static final EnumEntries $ENTRIES;
    private static final FailureReason[] $VALUES;
    private final String key;
    public static final FailureReason QUALITY = new FailureReason("QUALITY", 0, "quality");
    public static final FailureReason FRESHNESS = new FailureReason("FRESHNESS", 1, "freshness");
    public static final FailureReason CLOSED = new FailureReason("CLOSED", 2, "closed");

    private static final FailureReason[] $values() {
        return new FailureReason[]{QUALITY, FRESHNESS, CLOSED};
    }

    public static EnumEntries<FailureReason> getEntries() {
        return $ENTRIES;
    }

    public static FailureReason valueOf(String str) {
        return (FailureReason) Enum.valueOf(FailureReason.class, str);
    }

    public static FailureReason[] values() {
        return (FailureReason[]) $VALUES.clone();
    }

    private FailureReason(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        FailureReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
