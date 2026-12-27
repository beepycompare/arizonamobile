package io.appmetrica.analytics.impl;

import kotlin.enums.EnumEntriesKt;
public final class M {
    public static final M f661a;
    public static final M b;
    public static final M c;
    public static final M d;
    public static final M[] e;

    static {
        M m = new M("ALLOWED", 0);
        f661a = m;
        M m2 = new M("FORBIDDEN_BY_CLIENT_CONFIG", 1);
        b = m2;
        M m3 = new M("FORBIDDEN_BY_REMOTE_CONFIG", 2);
        c = m3;
        M m4 = new M("UNKNOWN", 3);
        d = m4;
        M[] mArr = {m, m2, m3, m4};
        e = mArr;
        EnumEntriesKt.enumEntries(mArr);
    }

    public M(String str, int i) {
    }

    public static M valueOf(String str) {
        return (M) Enum.valueOf(M.class, str);
    }

    public static M[] values() {
        return (M[]) e.clone();
    }
}
