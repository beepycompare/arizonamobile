package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class Bd {
    public final String f480a;
    public final boolean b;

    public Bd(String str, boolean z) {
        this.f480a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Bd) {
            Bd bd = (Bd) obj;
            return Intrinsics.areEqual(this.f480a, bd.f480a) && this.b == bd.b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f480a.hashCode() * 31);
    }

    public final String toString() {
        return "ModuleStatus(moduleName=" + this.f480a + ", loaded=" + this.b + ')';
    }
}
