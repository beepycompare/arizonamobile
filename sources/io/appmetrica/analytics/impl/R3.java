package io.appmetrica.analytics.impl;
public final class R3 extends AbstractC0341j8 {
    @Override
    public final boolean a(I3 i3, I3 i32) {
        if (Oo.a(i32.f591a)) {
            return true;
        }
        if (Oo.a(i3.f591a)) {
            return false;
        }
        EnumC0393l8 enumC0393l8 = i3.b;
        if (enumC0393l8 == EnumC0393l8.d) {
            if (((Number) this.f1052a.a(enumC0393l8)).intValue() >= ((Number) this.f1052a.a(i32.b)).intValue()) {
                return true;
            }
        } else if (((Number) this.f1052a.a(enumC0393l8)).intValue() > ((Number) this.f1052a.a(i32.b)).intValue()) {
            return true;
        }
        return false;
    }
}
