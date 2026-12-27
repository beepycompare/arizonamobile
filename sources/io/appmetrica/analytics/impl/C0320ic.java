package io.appmetrica.analytics.impl;

import java.util.HashMap;
public final class C0320ic implements InterfaceC0672w2 {
    public final D4 f1038a;

    public C0320ic(D4 d4) {
        this.f1038a = d4;
    }

    @Override
    public final Io a(Go go, Io io2) {
        int i = go.b;
        int i2 = this.f1038a.f513a;
        if (i == i2) {
            if (((Io) ((HashMap) go.f575a.get(io2.b)).get(new String(io2.f607a))) != null) {
                ((HashMap) go.f575a.get(io2.b)).put(new String(io2.f607a), io2);
                return io2;
            }
        } else if (i < i2) {
            ((HashMap) go.f575a.get(io2.b)).put(new String(io2.f607a), io2);
            go.b++;
        }
        return io2;
    }
}
