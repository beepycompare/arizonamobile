package io.appmetrica.analytics.impl;

import kotlin.enums.EnumEntriesKt;
public final class EnumC0393l8 {
    public static final C0367k8 b;
    public static final EnumC0393l8 c;
    public static final EnumC0393l8 d;
    public static final EnumC0393l8 e;
    public static final EnumC0393l8 f;
    public static final EnumC0393l8[] g;
    public final String f1080a;

    static {
        EnumC0393l8 enumC0393l8 = new EnumC0393l8(0, "UNDEFINED", "UNDEFINED");
        c = enumC0393l8;
        EnumC0393l8 enumC0393l82 = new EnumC0393l8(1, "APP", "APP");
        d = enumC0393l82;
        EnumC0393l8 enumC0393l83 = new EnumC0393l8(2, "SATELLITE", "SATELLITE");
        e = enumC0393l83;
        EnumC0393l8 enumC0393l84 = new EnumC0393l8(3, "RETAIL", "RETAIL");
        f = enumC0393l84;
        EnumC0393l8[] enumC0393l8Arr = {enumC0393l8, enumC0393l82, enumC0393l83, enumC0393l84};
        g = enumC0393l8Arr;
        EnumEntriesKt.enumEntries(enumC0393l8Arr);
        b = new C0367k8();
    }

    public EnumC0393l8(int i, String str, String str2) {
        this.f1080a = str2;
    }

    public static EnumC0393l8 valueOf(String str) {
        return (EnumC0393l8) Enum.valueOf(EnumC0393l8.class, str);
    }

    public static EnumC0393l8[] values() {
        return (EnumC0393l8[]) g.clone();
    }
}
