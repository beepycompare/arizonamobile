package com.arizonagames.feature.arizona.moonbonuses;

import androidx.media3.extractor.text.ttml.TtmlNode;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0080\u0081\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0016B5\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\b\u0001\u0010\u0006\u001a\u00020\u0003:\u0002\b\u0007\u0012\f\b\u0001\u0010\b\u001a\u00020\u0003:\u0002\b\t¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u001b\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u0092\u0002\u0002\b\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0017"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "", TtmlNode.ATTR_ID, "", "defaultDurationSec", "", "titleRes", "Landroidx/annotation/StringRes;", "iconRes", "Landroidx/annotation/DrawableRes;", "<init>", "(Ljava/lang/String;IIJII)V", "getId", "()I", "getDefaultDurationSec", "()J", "getTitleRes", "getIconRes", "DOUBLE_VEIN", "FAST_PICKAXE", "LUNAR_MAGNET", "LUNAR_BARRIER", "Companion", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MoonBonusType {
    private static final EnumEntries $ENTRIES;
    private static final MoonBonusType[] $VALUES;
    public static final Companion Companion;
    private final long defaultDurationSec;
    private final int iconRes;
    private final int id;
    private final int titleRes;
    public static final MoonBonusType DOUBLE_VEIN = new MoonBonusType("DOUBLE_VEIN", 0, 0, 60, R.string.moon_bonus_double_vein, R.drawable.moon_bonus_double);
    public static final MoonBonusType FAST_PICKAXE = new MoonBonusType("FAST_PICKAXE", 1, 1, 60, R.string.moon_bonus_fast_pickaxe, R.drawable.moon_bonus_fast);
    public static final MoonBonusType LUNAR_MAGNET = new MoonBonusType("LUNAR_MAGNET", 2, 2, 60, R.string.moon_bonus_lunar_magnet, R.drawable.moon_bonus_magnet);
    public static final MoonBonusType LUNAR_BARRIER = new MoonBonusType("LUNAR_BARRIER", 3, 3, 180, R.string.moon_bonus_lunar_barrier, R.drawable.moon_bonus_barrier);

    private static final MoonBonusType[] $values() {
        return new MoonBonusType[]{DOUBLE_VEIN, FAST_PICKAXE, LUNAR_MAGNET, LUNAR_BARRIER};
    }

    public static EnumEntries<MoonBonusType> getEntries() {
        return $ENTRIES;
    }

    public static MoonBonusType valueOf(String str) {
        return (MoonBonusType) Enum.valueOf(MoonBonusType.class, str);
    }

    public static MoonBonusType[] values() {
        return (MoonBonusType[]) $VALUES.clone();
    }

    private MoonBonusType(String str, int i, int i2, long j, int i3, int i4) {
        this.id = i2;
        this.defaultDurationSec = j;
        this.titleRes = i3;
        this.iconRes = i4;
    }

    public final int getId() {
        return this.id;
    }

    public final long getDefaultDurationSec() {
        return this.defaultDurationSec;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    static {
        MoonBonusType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType$Companion;", "", "<init>", "()V", "byId", "Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", TtmlNode.ATTR_ID, "", "(Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/moonbonuses/MoonBonusType;", "moon-bonuses"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MoonBonusType byId(Integer num) {
            Object obj;
            Iterator<E> it = MoonBonusType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                int id = ((MoonBonusType) obj).getId();
                if (num != null && id == num.intValue()) {
                    break;
                }
            }
            return (MoonBonusType) obj;
        }
    }
}
