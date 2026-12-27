package com.arizonagames.feature.minigames.fishinggame.model;

import com.arizonagames.feature.minigames.fishcutting.FishCuttingSound;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingSound;", "", "key", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getKey", "()Ljava/lang/String;", "REEL", "PERFECT", "MISS", "RED_HIT", "BLUE_HIT", "JERK_WARNING", "JERK", "TENSION", "CLICK", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingSound {
    private static final EnumEntries $ENTRIES;
    private static final FishingSound[] $VALUES;
    private final String key;
    public static final FishingSound REEL = new FishingSound("REEL", 0, "reel_hit_green");
    public static final FishingSound PERFECT = new FishingSound("PERFECT", 1, "perfect_hit_yellow");
    public static final FishingSound MISS = new FishingSound("MISS", 2, "miss");
    public static final FishingSound RED_HIT = new FishingSound("RED_HIT", 3, "red_hit_red");
    public static final FishingSound BLUE_HIT = new FishingSound("BLUE_HIT", 4, "blue_hit_blue");
    public static final FishingSound JERK_WARNING = new FishingSound("JERK_WARNING", 5, "warn_jerk_warning");
    public static final FishingSound JERK = new FishingSound("JERK", 6, "jerk");
    public static final FishingSound TENSION = new FishingSound("TENSION", 7, "creak_tension_loop");
    public static final FishingSound CLICK = new FishingSound("CLICK", 8, FishCuttingSound.CLICK);

    private static final FishingSound[] $values() {
        return new FishingSound[]{REEL, PERFECT, MISS, RED_HIT, BLUE_HIT, JERK_WARNING, JERK, TENSION, CLICK};
    }

    public static EnumEntries<FishingSound> getEntries() {
        return $ENTRIES;
    }

    public static FishingSound valueOf(String str) {
        return (FishingSound) Enum.valueOf(FishingSound.class, str);
    }

    public static FishingSound[] values() {
        return (FishingSound[]) $VALUES.clone();
    }

    private FishingSound(String str, int i, String str2) {
        this.key = str2;
    }

    public final String getKey() {
        return this.key;
    }

    static {
        FishingSound[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
