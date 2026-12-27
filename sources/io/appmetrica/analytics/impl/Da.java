package io.appmetrica.analytics.impl;

import android.os.Bundle;
public final class Da extends Q4 {
    public Da(N4 n4) {
        super(n4);
    }

    @Override
    public final boolean a(C0236f6 c0236f6, L4 l4) {
        Bundle bundle = c0236f6.m;
        C0681wb c0681wb = bundle != null ? (C0681wb) bundle.getParcelable("io.appmetrica.analytics.impl.IdentifiersData") : null;
        if (c0681wb != null) {
            if (c0681wb.d) {
                F4 f4 = l4.b.d.f786a;
                Boolean bool = f4.n;
                Boolean bool2 = f4.i;
                Na.I.c().c(bool != null ? bool.booleanValue() : true);
                Na.I.h().b(bool2);
            }
        }
        this.f732a.a(c0681wb);
        return false;
    }
}
