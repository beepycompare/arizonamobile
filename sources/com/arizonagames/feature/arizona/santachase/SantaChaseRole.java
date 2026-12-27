package com.arizonagames.feature.arizona.santachase;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseRole;", "", "<init>", "(Ljava/lang/String;I)V", "SANTA", "CATCHER", "MOON", "Companion", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SantaChaseRole {
    private static final EnumEntries $ENTRIES;
    private static final SantaChaseRole[] $VALUES;
    public static final Companion Companion;
    public static final SantaChaseRole SANTA = new SantaChaseRole("SANTA", 0);
    public static final SantaChaseRole CATCHER = new SantaChaseRole("CATCHER", 1);
    public static final SantaChaseRole MOON = new SantaChaseRole("MOON", 2);

    private static final SantaChaseRole[] $values() {
        return new SantaChaseRole[]{SANTA, CATCHER, MOON};
    }

    public static EnumEntries<SantaChaseRole> getEntries() {
        return $ENTRIES;
    }

    public static SantaChaseRole valueOf(String str) {
        return (SantaChaseRole) Enum.valueOf(SantaChaseRole.class, str);
    }

    public static SantaChaseRole[] values() {
        return (SantaChaseRole[]) $VALUES.clone();
    }

    private SantaChaseRole(String str, int i) {
    }

    static {
        SantaChaseRole[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        Companion = new Companion(null);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/arizonagames/feature/arizona/santachase/SantaChaseRole$Companion;", "", "<init>", "()V", "fromPayload", "Lcom/arizonagames/feature/arizona/santachase/SantaChaseRole;", "payload", "", "santa-chase-intro"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SantaChaseRole fromPayload(String payload) {
            Intrinsics.checkNotNullParameter(payload, "payload");
            Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim(StringsKt.trim((CharSequence) payload).toString(), '\"'));
            if (intOrNull != null && intOrNull.intValue() == 0) {
                return SantaChaseRole.SANTA;
            }
            if (intOrNull != null && intOrNull.intValue() == 1) {
                return SantaChaseRole.CATCHER;
            }
            if (intOrNull != null && intOrNull.intValue() == 2) {
                return SantaChaseRole.MOON;
            }
            return null;
        }
    }
}
