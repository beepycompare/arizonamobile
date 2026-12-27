package io.appmetrica.analytics.impl;

import kotlin.enums.EnumEntriesKt;
public final class EnumC0214ea {
    public static final EnumC0214ea f968a;
    public static final EnumC0214ea b;
    public static final EnumC0214ea c;
    public static final EnumC0214ea d;
    public static final EnumC0214ea e;
    public static final EnumC0214ea f;
    public static final EnumC0214ea[] g;

    static {
        EnumC0214ea enumC0214ea = new EnumC0214ea("UNKNOWN", 0);
        EnumC0214ea enumC0214ea2 = new EnumC0214ea("APPSFLYER", 1);
        f968a = enumC0214ea2;
        EnumC0214ea enumC0214ea3 = new EnumC0214ea("ADJUST", 2);
        b = enumC0214ea3;
        EnumC0214ea enumC0214ea4 = new EnumC0214ea("KOCHAVA", 3);
        c = enumC0214ea4;
        EnumC0214ea enumC0214ea5 = new EnumC0214ea("TENJIN", 4);
        d = enumC0214ea5;
        EnumC0214ea enumC0214ea6 = new EnumC0214ea("AIRBRIDGE", 5);
        e = enumC0214ea6;
        EnumC0214ea enumC0214ea7 = new EnumC0214ea("SINGULAR", 6);
        f = enumC0214ea7;
        EnumC0214ea[] enumC0214eaArr = {enumC0214ea, enumC0214ea2, enumC0214ea3, enumC0214ea4, enumC0214ea5, enumC0214ea6, enumC0214ea7};
        g = enumC0214eaArr;
        EnumEntriesKt.enumEntries(enumC0214eaArr);
    }

    public EnumC0214ea(String str, int i) {
    }

    public static EnumC0214ea valueOf(String str) {
        return (EnumC0214ea) Enum.valueOf(EnumC0214ea.class, str);
    }

    public static EnumC0214ea[] values() {
        return (EnumC0214ea[]) g.clone();
    }
}
