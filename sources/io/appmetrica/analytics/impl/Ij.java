package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Ij implements InterfaceC0700x4 {
    @Override
    public final Hj a(Context context, C0597t5 c0597t5, C0260g4 c0260g4, G4 g4) {
        Rg rg;
        Pc pc = new Pc(c0260g4.b, c0260g4.f996a);
        synchronized (c0597t5) {
            rg = (Rg) c0597t5.f1214a.get(pc.toString());
        }
        return new Hj(rg);
    }
}
