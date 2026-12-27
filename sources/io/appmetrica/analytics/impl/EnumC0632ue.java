package io.appmetrica.analytics.impl;

import com.google.android.gms.stats.CodePackage;
import kotlin.enums.EnumEntriesKt;
public final class EnumC0632ue {
    public static final EnumC0632ue f1236a;
    public static final EnumC0632ue b;
    public static final EnumC0632ue[] c;

    static {
        EnumC0632ue enumC0632ue = new EnumC0632ue("REPORT", 0);
        f1236a = enumC0632ue;
        EnumC0632ue enumC0632ue2 = new EnumC0632ue(CodePackage.LOCATION, 1);
        EnumC0632ue enumC0632ue3 = new EnumC0632ue("STARTUP", 2);
        b = enumC0632ue3;
        EnumC0632ue[] enumC0632ueArr = {enumC0632ue, enumC0632ue2, enumC0632ue3, new EnumC0632ue("DIAGNOSTIC", 3)};
        c = enumC0632ueArr;
        EnumEntriesKt.enumEntries(enumC0632ueArr);
    }

    public EnumC0632ue(String str, int i) {
    }

    public static EnumC0632ue valueOf(String str) {
        return (EnumC0632ue) Enum.valueOf(EnumC0632ue.class, str);
    }

    public static EnumC0632ue[] values() {
        return (EnumC0632ue[]) c.clone();
    }
}
