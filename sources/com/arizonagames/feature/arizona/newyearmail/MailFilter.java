package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailFilter;", "", "<init>", "(Ljava/lang/String;I)V", "ALL", "NEW", "SOON", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailFilter {
    private static final EnumEntries $ENTRIES;
    private static final MailFilter[] $VALUES;
    public static final MailFilter ALL = new MailFilter("ALL", 0);
    public static final MailFilter NEW = new MailFilter("NEW", 1);
    public static final MailFilter SOON = new MailFilter("SOON", 2);

    private static final MailFilter[] $values() {
        return new MailFilter[]{ALL, NEW, SOON};
    }

    public static EnumEntries<MailFilter> getEntries() {
        return $ENTRIES;
    }

    public static MailFilter valueOf(String str) {
        return (MailFilter) Enum.valueOf(MailFilter.class, str);
    }

    public static MailFilter[] values() {
        return (MailFilter[]) $VALUES.clone();
    }

    static {
        MailFilter[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private MailFilter(String str, int i) {
    }
}
