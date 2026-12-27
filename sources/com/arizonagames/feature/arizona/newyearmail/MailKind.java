package com.arizonagames.feature.arizona.newyearmail;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u0000 \u00062\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0007"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "", "<init>", "(Ljava/lang/String;I)V", "NORMAL", "MIDNIGHT", "Companion", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MailKind {
    private static final EnumEntries $ENTRIES;
    private static final MailKind[] $VALUES;
    public static final Companion Companion;
    public static final MailKind NORMAL = new MailKind("NORMAL", 0);
    public static final MailKind MIDNIGHT = new MailKind("MIDNIGHT", 1);

    private static final MailKind[] $values() {
        return new MailKind[]{NORMAL, MIDNIGHT};
    }

    public static EnumEntries<MailKind> getEntries() {
        return $ENTRIES;
    }

    public static MailKind valueOf(String str) {
        return (MailKind) Enum.valueOf(MailKind.class, str);
    }

    public static MailKind[] values() {
        return (MailKind[]) $VALUES.clone();
    }

    private MailKind(String str, int i) {
    }

    static {
        MailKind[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/arizonagames/feature/arizona/newyearmail/MailKind$Companion;", "", "<init>", "()V", "of", "Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "kind", "", "(Ljava/lang/Integer;)Lcom/arizonagames/feature/arizona/newyearmail/MailKind;", "new-year-mail"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MailKind of(Integer num) {
            return (num != null && num.intValue() == 1) ? MailKind.MIDNIGHT : MailKind.NORMAL;
        }
    }
}
