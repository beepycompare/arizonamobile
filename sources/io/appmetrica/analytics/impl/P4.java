package io.appmetrica.analytics.impl;
public final class P4 {
    public final C0294hc f719a;

    public P4() {
        this(Na.k().l());
    }

    public static U4 a(N4 n4) {
        return new U4(new S4(n4), n4);
    }

    public P4(C0294hc c0294hc) {
        this.f719a = c0294hc;
    }

    public final Mn a(N4 n4, C0176cn c0176cn) {
        Mn mn = new Mn(n4, new Yg(c0176cn));
        C0294hc c0294hc = this.f719a;
        synchronized (c0294hc) {
            c0294hc.c.add(mn);
        }
        return mn;
    }
}
