package io.appmetrica.analytics.impl;
public final class Rj implements InterfaceC0474ob {
    public final Throwable f754a;

    public Rj(Throwable th) {
        this.f754a = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportUnhandledException(this.f754a);
    }
}
