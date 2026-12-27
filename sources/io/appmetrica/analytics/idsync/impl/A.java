package io.appmetrica.analytics.idsync.impl;

import com.arizonagames.feature.minigames.fishcutting.FishCuttingProtocol;
import kotlin.enums.EnumEntriesKt;
public final class A {
    public static final z b;
    public static final A c;
    public static final A d;
    public static final A e;
    public static final A[] f;
    public final String f420a;

    static {
        A a2 = new A("NONE", 0, "none");
        c = a2;
        A a3 = new A("SUCCESS", 1, "success");
        d = a3;
        A a4 = new A("INCOMPATIBLE_PRECONDITION", 2, "incompatible_precondition");
        A a5 = new A("FAILURE", 3, FishCuttingProtocol.RESULT_FAILURE);
        e = a5;
        A[] aArr = {a2, a3, a4, a5};
        f = aArr;
        EnumEntriesKt.enumEntries(aArr);
        b = new z();
    }

    public A(String str, int i, String str2) {
        this.f420a = str2;
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f.clone();
    }
}
