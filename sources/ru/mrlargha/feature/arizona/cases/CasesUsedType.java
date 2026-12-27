package ru.mrlargha.feature.arizona.cases;

import coil3.network.internal.UtilsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lru/mrlargha/feature/arizona/cases/CasesUsedType;", "", "<init>", "(Ljava/lang/String;I)V", UtilsKt.HTTP_METHOD_GET, "SCHISM", "cases"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CasesUsedType {
    private static final EnumEntries $ENTRIES;
    private static final CasesUsedType[] $VALUES;
    public static final CasesUsedType GET = new CasesUsedType(UtilsKt.HTTP_METHOD_GET, 0);
    public static final CasesUsedType SCHISM = new CasesUsedType("SCHISM", 1);

    private static final CasesUsedType[] $values() {
        return new CasesUsedType[]{GET, SCHISM};
    }

    public static EnumEntries<CasesUsedType> getEntries() {
        return $ENTRIES;
    }

    public static CasesUsedType valueOf(String str) {
        return (CasesUsedType) Enum.valueOf(CasesUsedType.class, str);
    }

    public static CasesUsedType[] values() {
        return (CasesUsedType[]) $VALUES.clone();
    }

    private CasesUsedType(String str, int i) {
    }

    static {
        CasesUsedType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
