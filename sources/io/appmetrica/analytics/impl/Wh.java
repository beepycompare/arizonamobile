package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Wh implements InterfaceC0700x4 {
    public final InterfaceC0468o5 f830a;

    public Wh(InterfaceC0468o5 interfaceC0468o5) {
        this.f830a = interfaceC0468o5;
    }

    @Override
    public final Qg a(Context context, C0597t5 c0597t5, C0260g4 c0260g4, G4 g4) {
        Rg rg;
        C0261g5 c0261g5 = new C0261g5(c0260g4.b, c0260g4.f996a);
        Sg sg = new Sg(this.f830a);
        synchronized (c0597t5) {
            rg = (Rg) c0597t5.a(c0261g5, g4, sg, c0597t5.f1214a);
        }
        return new Qg(context, rg);
    }
}
