package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
public final class J3 implements InterfaceC0316i8 {
    public final I3 f612a;
    public final List b;

    public J3(I3 i3, List<I3> list) {
        this.f612a = i3;
        this.b = list;
    }

    public final J3 a(I3 i3, List<I3> list) {
        return new J3(i3, list);
    }

    @Override
    public final Object b() {
        return this.f612a;
    }

    public final I3 c() {
        return this.f612a;
    }

    public final List<I3> d() {
        return this.b;
    }

    public final I3 e() {
        return this.f612a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J3) {
            J3 j3 = (J3) obj;
            return Intrinsics.areEqual(this.f612a, j3.f612a) && Intrinsics.areEqual(this.b, j3.b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f612a.hashCode() * 31);
    }

    public final String toString() {
        return "ClidsInfo(chosen=" + this.f612a + ", candidates=" + this.b + ')';
    }

    public static J3 a(J3 j3, I3 i3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            i3 = j3.f612a;
        }
        if ((i & 2) != 0) {
            list = j3.b;
        }
        j3.getClass();
        return new J3(i3, list);
    }

    @Override
    public final List<I3> a() {
        return this.b;
    }
}
