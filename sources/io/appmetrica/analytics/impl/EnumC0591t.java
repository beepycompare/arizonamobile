package io.appmetrica.analytics.impl;

import kotlin.enums.EnumEntriesKt;
public final class EnumC0591t {
    public static final EnumC0591t[] f1211a;

    static {
        EnumC0591t[] enumC0591tArr = {new EnumC0591t(0, "AUTOCOLLECTED", "autocollected"), new EnumC0591t(1, "MANUAL", "manual")};
        f1211a = enumC0591tArr;
        EnumEntriesKt.enumEntries(enumC0591tArr);
    }

    public EnumC0591t(int i, String str, String str2) {
    }

    public static EnumC0591t valueOf(String str) {
        return (EnumC0591t) Enum.valueOf(EnumC0591t.class, str);
    }

    public static EnumC0591t[] values() {
        return (EnumC0591t[]) f1211a.clone();
    }
}
