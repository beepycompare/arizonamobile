package com.arizonagames.feature.arizona.bank.pages;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/bank/pages/CurrencyHistoryRange;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "bank"}, k = 1, mv = {2, 4, 0}, xi = 48)
final class CurrencyHistoryRange {
    private static final EnumEntries $ENTRIES;
    private static final CurrencyHistoryRange[] $VALUES;
    public static final CurrencyHistoryRange DAY = new CurrencyHistoryRange("DAY", 0);
    public static final CurrencyHistoryRange WEEK = new CurrencyHistoryRange("WEEK", 1);
    public static final CurrencyHistoryRange MONTH = new CurrencyHistoryRange("MONTH", 2);

    private static final CurrencyHistoryRange[] $values() {
        return new CurrencyHistoryRange[]{DAY, WEEK, MONTH};
    }

    public static EnumEntries<CurrencyHistoryRange> getEntries() {
        return $ENTRIES;
    }

    public static CurrencyHistoryRange valueOf(String str) {
        return (CurrencyHistoryRange) Enum.valueOf(CurrencyHistoryRange.class, str);
    }

    public static CurrencyHistoryRange[] values() {
        return (CurrencyHistoryRange[]) $VALUES.clone();
    }

    private CurrencyHistoryRange(String str, int i) {
    }

    static {
        CurrencyHistoryRange[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
