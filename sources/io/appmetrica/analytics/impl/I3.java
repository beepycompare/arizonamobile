package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
public final class I3 implements InterfaceC0419m8 {
    public final Map f594a;
    public final EnumC0393l8 b;

    public I3(Map<String, String> map, EnumC0393l8 enumC0393l8) {
        this.f594a = map;
        this.b = enumC0393l8;
    }

    public final I3 a(Map<String, String> map, EnumC0393l8 enumC0393l8) {
        return new I3(map, enumC0393l8);
    }

    public final Map<String, String> b() {
        return this.f594a;
    }

    public final EnumC0393l8 c() {
        return this.b;
    }

    public final Map<String, String> d() {
        return this.f594a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof I3) {
            I3 i3 = (I3) obj;
            return Intrinsics.areEqual(this.f594a, i3.f594a) && this.b == i3.b;
        }
        return false;
    }

    public final int hashCode() {
        Map map = this.f594a;
        return this.b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        return "Candidate(clids=" + this.f594a + ", source=" + this.b + ')';
    }

    public static I3 a(I3 i3, Map map, EnumC0393l8 enumC0393l8, int i, Object obj) {
        if ((i & 1) != 0) {
            map = i3.f594a;
        }
        if ((i & 2) != 0) {
            enumC0393l8 = i3.b;
        }
        i3.getClass();
        return new I3(map, enumC0393l8);
    }

    @Override
    public final EnumC0393l8 a() {
        return this.b;
    }
}
