package com.arizonagames.feature.minigames.fishinggame.model;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0080\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "EASY", "MEDIUM", "HARD", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingDifficulty {
    private static final EnumEntries $ENTRIES;
    private static final FishingDifficulty[] $VALUES;
    public static final Companion Companion;
    private final String key;
    public static final FishingDifficulty EASY = new FishingDifficulty("EASY", 0, "easy");
    public static final FishingDifficulty MEDIUM = new FishingDifficulty("MEDIUM", 1, "medium");
    public static final FishingDifficulty HARD = new FishingDifficulty("HARD", 2, "hard");

    private static final FishingDifficulty[] $values() {
        return new FishingDifficulty[]{EASY, MEDIUM, HARD};
    }

    public static EnumEntries<FishingDifficulty> getEntries() {
        return $ENTRIES;
    }

    public static FishingDifficulty valueOf(String str) {
        return (FishingDifficulty) Enum.valueOf(FishingDifficulty.class, str);
    }

    public static FishingDifficulty[] values() {
        return (FishingDifficulty[]) $VALUES.clone();
    }

    private FishingDifficulty(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        FishingDifficulty[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty$Companion;", "", "<init>", "()V", "from", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingDifficulty;", "key", "", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FishingDifficulty from(String str) {
            String str2;
            Iterator<E> it = FishingDifficulty.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (StringsKt.equals(((FishingDifficulty) next).getKey(), str != null ? StringsKt.trim((CharSequence) str).toString() : null, true)) {
                    str2 = next;
                    break;
                }
            }
            FishingDifficulty fishingDifficulty = (FishingDifficulty) str2;
            return fishingDifficulty == null ? FishingDifficulty.EASY : fishingDifficulty;
        }
    }
}
