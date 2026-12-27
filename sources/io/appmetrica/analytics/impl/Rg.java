package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Rg implements InterfaceC0588sm, InterfaceC0319ib {
    public final Context f755a;
    public final C0261g5 b;
    public final C0287h5 c;
    public final C0176cn d;
    public final InterfaceC0448nb e;

    public Rg(Context context, C0261g5 c0261g5, G4 g4, InterfaceC0468o5 interfaceC0468o5, C0287h5 c0287h5, C0355jm c0355jm) {
        this.f755a = context;
        this.b = c0261g5;
        this.c = c0287h5;
        C0176cn a2 = c0355jm.a(context, c0261g5, g4.f564a);
        this.d = a2;
        this.e = interfaceC0468o5.a(context, c0261g5, g4.b, a2);
        c0355jm.a(c0261g5, this);
    }

    public final C0261g5 a() {
        return this.b;
    }

    public final Context b() {
        return this.f755a;
    }

    public final void a(InterfaceC0674w4 interfaceC0674w4) {
        this.c.f1014a.add(interfaceC0674w4);
    }

    public final void b(InterfaceC0674w4 interfaceC0674w4) {
        this.c.f1014a.remove(interfaceC0674w4);
        if (this.c.f1014a.isEmpty()) {
            ((InterfaceC0267gb) this.e).c();
        }
    }

    @Override
    public final void a(Hm hm) {
        ((C0442n5) this.e).a(hm);
    }

    @Override
    public final void a(EnumC0407lm enumC0407lm, Hm hm) {
        ((C0442n5) this.e).getClass();
    }

    @Override
    public final void a(G4 g4) {
        this.d.a(g4.f564a);
        this.e.a(g4.b);
    }

    public final void a(C0236f6 c0236f6, G4 g4) {
        if (!Q9.c.contains(Db.a(c0236f6.d))) {
            this.e.a(g4.b);
        }
        ((C0442n5) this.e).a(c0236f6);
    }

    public Rg(Context context, C0261g5 c0261g5, G4 g4, InterfaceC0468o5 interfaceC0468o5) {
        this(context, c0261g5, g4, interfaceC0468o5, new C0287h5(), C0355jm.a());
    }
}
