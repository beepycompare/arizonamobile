package com.arizonagames.feature.minigames.fishcutting.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/minigames/fishcutting/model/FeedbackType;", "", "<init>", "(Ljava/lang/String;I)V", "PERFECT", "CROOKED", "ACCURACY", "fish-cutting"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FeedbackType {
    private static final EnumEntries $ENTRIES;
    private static final FeedbackType[] $VALUES;
    public static final FeedbackType PERFECT = new FeedbackType("PERFECT", 0);
    public static final FeedbackType CROOKED = new FeedbackType("CROOKED", 1);
    public static final FeedbackType ACCURACY = new FeedbackType("ACCURACY", 2);

    private static final FeedbackType[] $values() {
        return new FeedbackType[]{PERFECT, CROOKED, ACCURACY};
    }

    public static EnumEntries<FeedbackType> getEntries() {
        return $ENTRIES;
    }

    public static FeedbackType valueOf(String str) {
        return (FeedbackType) Enum.valueOf(FeedbackType.class, str);
    }

    public static FeedbackType[] values() {
        return (FeedbackType[]) $VALUES.clone();
    }

    private FeedbackType(String str, int i) {
    }

    static {
        FeedbackType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
