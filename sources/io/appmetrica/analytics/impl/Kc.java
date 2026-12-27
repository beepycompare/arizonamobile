package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;
public final class Kc {
    public int f631a = 5;
    public final C0203e b;

    public Kc(InterfaceC0308i0 interfaceC0308i0) {
        this.b = new C0203e(new C0242fc(interfaceC0308i0));
    }

    public static final void b(AnrListener anrListener) {
        anrListener.onAppNotResponding();
    }

    public final void a(final AnrListener anrListener) {
        C0203e c0203e = this.b;
        c0203e.f956a.add(new InterfaceC0152c() {
            @Override
            public final void onAppNotResponding() {
                Kc.b(AnrListener.this);
            }
        });
    }
}
