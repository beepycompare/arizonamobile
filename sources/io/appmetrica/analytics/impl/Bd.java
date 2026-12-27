package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;
public final class Bd {
    public final String f483a;
    public final boolean b;

    public Bd(String str, boolean z) {
        this.f483a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Bd) {
            Bd bd = (Bd) obj;
            return Intrinsics.areEqual(this.f483a, bd.f483a) && this.b == bd.b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f483a.hashCode() * 31);
    }

    public final String toString() {
        return "ModuleStatus(moduleName=" + this.f483a + ", loaded=" + this.b + ')';
    }
}
