package com.arizonagames.feature.arizona.family;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/arizonagames/feature/arizona/family/FamilyMapIcon;", "", "drawableRes", "", "<init>", "(Ljava/lang/String;ILjava/lang/Integer;)V", "getDrawableRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "NONE", "BUSINESS", "OIL", "TRUCK", "FACTORY", "family"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class FamilyMapIcon {
    private static final EnumEntries $ENTRIES;
    private static final FamilyMapIcon[] $VALUES;
    private final Integer drawableRes;
    public static final FamilyMapIcon NONE = new FamilyMapIcon("NONE", 0, null);
    public static final FamilyMapIcon BUSINESS = new FamilyMapIcon("BUSINESS", 1, Integer.valueOf(R.drawable.family_map_business));
    public static final FamilyMapIcon OIL = new FamilyMapIcon("OIL", 2, Integer.valueOf(R.drawable.family_map_oil_barrel));
    public static final FamilyMapIcon TRUCK = new FamilyMapIcon("TRUCK", 3, Integer.valueOf(R.drawable.family_map_factory));
    public static final FamilyMapIcon FACTORY = new FamilyMapIcon("FACTORY", 4, Integer.valueOf(R.drawable.family_map_factory));

    private static final FamilyMapIcon[] $values() {
        return new FamilyMapIcon[]{NONE, BUSINESS, OIL, TRUCK, FACTORY};
    }

    public static EnumEntries<FamilyMapIcon> getEntries() {
        return $ENTRIES;
    }

    public static FamilyMapIcon valueOf(String str) {
        return (FamilyMapIcon) Enum.valueOf(FamilyMapIcon.class, str);
    }

    public static FamilyMapIcon[] values() {
        return (FamilyMapIcon[]) $VALUES.clone();
    }

    private FamilyMapIcon(String str, int i, Integer num) {
        this.drawableRes = num;
    }

    public final Integer getDrawableRes() {
        return this.drawableRes;
    }

    static {
        FamilyMapIcon[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
