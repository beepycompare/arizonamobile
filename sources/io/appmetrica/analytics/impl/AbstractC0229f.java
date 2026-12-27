package io.appmetrica.analytics.impl;

import android.content.Context;
public abstract class AbstractC0229f implements InterfaceC0674w4 {
    public final Context f977a;
    public final Rg b;

    public AbstractC0229f(Context context, Rg rg) {
        this.f977a = context.getApplicationContext();
        this.b = rg;
        rg.a(this);
        Na.k().n().b(this);
    }

    @Override
    public final void a(C0236f6 c0236f6, G4 g4) {
        b(c0236f6, g4);
    }

    public final Rg b() {
        return this.b;
    }

    public abstract void b(C0236f6 c0236f6, G4 g4);

    public final Context c() {
        return this.f977a;
    }

    @Override
    public final void a() {
        this.b.b(this);
        Na.I.m().a(this);
    }
}
