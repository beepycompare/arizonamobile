package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class G5 {
    public final String f562a;

    public G5(String str) {
        this.f562a = str;
    }

    public final String a() {
        return this.f562a;
    }

    public final String b() {
        return this.f562a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof G5) && Intrinsics.areEqual(this.f562a, ((G5) obj).f562a);
    }

    public final int hashCode() {
        return this.f562a.hashCode();
    }

    public final String toString() {
        return "ConstantModuleEntryPointProvider(className=" + this.f562a + ')';
    }

    public final G5 a(String str) {
        return new G5(str);
    }

    public static G5 a(G5 g5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = g5.f562a;
        }
        g5.getClass();
        return new G5(str);
    }
}
