package ru.mrlargha.commonui.elements.hud.presentation;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lru/mrlargha/commonui/elements/hud/presentation/TypeTaximeterValue;", "", "<init>", "(Ljava/lang/String;I)V", "PRISE", "PERCENT", "TEXT", "TIME", "CommonUI"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TypeTaximeterValue {
    private static final EnumEntries $ENTRIES;
    private static final TypeTaximeterValue[] $VALUES;
    public static final TypeTaximeterValue PRISE = new TypeTaximeterValue("PRISE", 0);
    public static final TypeTaximeterValue PERCENT = new TypeTaximeterValue("PERCENT", 1);
    public static final TypeTaximeterValue TEXT = new TypeTaximeterValue("TEXT", 2);
    public static final TypeTaximeterValue TIME = new TypeTaximeterValue("TIME", 3);

    private static final TypeTaximeterValue[] $values() {
        return new TypeTaximeterValue[]{PRISE, PERCENT, TEXT, TIME};
    }

    public static EnumEntries<TypeTaximeterValue> getEntries() {
        return $ENTRIES;
    }

    public static TypeTaximeterValue valueOf(String str) {
        return (TypeTaximeterValue) Enum.valueOf(TypeTaximeterValue.class, str);
    }

    public static TypeTaximeterValue[] values() {
        return (TypeTaximeterValue[]) $VALUES.clone();
    }

    private TypeTaximeterValue(String str, int i) {
    }

    static {
        TypeTaximeterValue[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
