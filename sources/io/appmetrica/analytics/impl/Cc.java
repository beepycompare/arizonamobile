package io.appmetrica.analytics.impl;

import android.content.Context;
public final class Cc implements InterfaceC0700x4 {
    @Override
    public final L4 a(Context context, C0597t5 c0597t5, C0260g4 c0260g4, G4 g4) {
        N4 n4;
        M4 m4 = new M4(c0260g4.b);
        O4 o4 = new O4();
        synchronized (c0597t5) {
            n4 = (N4) c0597t5.a(m4, g4, o4, c0597t5.b);
        }
        return new L4(context, n4, g4);
    }
}
