package com.arizonagames.feature.minigames.fishinggame.model;

import com.arizonagames.feature.arizona.santachase.SantaChaseIntroScreen;
import com.arizonagames.feature.minigames.fishinggame.R;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.messaging.Constants;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0080\u0081\u0002\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0019B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\b\u0001\u0010\u0004\u001a\u00020\u0005:\u0002\b\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fj\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018¨\u0006\u001a"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRarity;", "", "key", "", Constants.ScionAnalytics.PARAM_LABEL, "", "Landroidx/annotation/StringRes;", SantaChaseIntroScreen.ANNOTATION_ACCENT, "tagStart", "tagEnd", "<init>", "(Ljava/lang/String;ILjava/lang/String;IIII)V", "getKey", "()Ljava/lang/String;", "getLabel", "()I", "getAccent", "getTagStart", "getTagEnd", CodePackage.COMMON, "UNCOMMON", "RARE", "EPIC", "LEGEND", "SPECIAL", "Companion", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FishingRarity {
    private static final EnumEntries $ENTRIES;
    private static final FishingRarity[] $VALUES;
    public static final Companion Companion;
    private final int accent;
    private final String key;
    private final int label;
    private final int tagEnd;
    private final int tagStart;
    public static final FishingRarity COMMON = new FishingRarity(CodePackage.COMMON, 0, "common", R.string.fishing_game_rarity_common, -3946033, -7368817, -1);
    public static final FishingRarity UNCOMMON = new FishingRarity("UNCOMMON", 1, "uncommon", R.string.fishing_game_rarity_uncommon, -10299061, -5180004, -10299061);
    public static final FishingRarity RARE = new FishingRarity("RARE", 2, "rare", R.string.fishing_game_rarity_rare, -10956840, -4916481, -10956840);
    public static final FishingRarity EPIC = new FishingRarity("EPIC", 3, "epic", R.string.fishing_game_rarity_epic, -5347859, -2314753, -5347859);
    public static final FishingRarity LEGEND = new FishingRarity("LEGEND", 4, "legend", R.string.fishing_game_rarity_legend, -2383599, -9894, -2384111);
    public static final FishingRarity SPECIAL = new FishingRarity("SPECIAL", 5, "special", R.string.fishing_game_rarity_special, -30158, -13440, -30158);

    private static final FishingRarity[] $values() {
        return new FishingRarity[]{COMMON, UNCOMMON, RARE, EPIC, LEGEND, SPECIAL};
    }

    public static EnumEntries<FishingRarity> getEntries() {
        return $ENTRIES;
    }

    public static FishingRarity valueOf(String str) {
        return (FishingRarity) Enum.valueOf(FishingRarity.class, str);
    }

    public static FishingRarity[] values() {
        return (FishingRarity[]) $VALUES.clone();
    }

    private FishingRarity(String str, int i, String str2, int i2, int i3, int i4, int i5) {
        this.key = str2;
        this.label = i2;
        this.accent = i3;
        this.tagStart = i4;
        this.tagEnd = i5;
    }

    public final String getKey() {
        return this.key;
    }

    public final int getLabel() {
        return this.label;
    }

    public final int getAccent() {
        return this.accent;
    }

    public final int getTagStart() {
        return this.tagStart;
    }

    public final int getTagEnd() {
        return this.tagEnd;
    }

    static {
        FishingRarity[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRarity$Companion;", "", "<init>", "()V", "from", "Lcom/arizonagames/feature/minigames/fishinggame/model/FishingRarity;", "key", "", "special", "", "fishing-game"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final FishingRarity from(String str, boolean z) {
            Object obj;
            String obj2;
            if (z) {
                return FishingRarity.SPECIAL;
            }
            Iterator<E> it = FishingRarity.getEntries().iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String key = ((FishingRarity) next).getKey();
                if (str != null && (obj2 = StringsKt.trim((CharSequence) str).toString()) != null) {
                    obj = obj2.toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(obj, "toLowerCase(...)");
                }
                if (Intrinsics.areEqual(key, obj)) {
                    obj = next;
                    break;
                }
            }
            FishingRarity fishingRarity = (FishingRarity) obj;
            return fishingRarity == null ? FishingRarity.COMMON : fishingRarity;
        }
    }
}
