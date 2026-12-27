package io.appmetrica.analytics.impl;
public final class Rj implements InterfaceC0474ob {
    public final Throwable f757a;

    public Rj(Throwable th) {
        this.f757a = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportUnhandledException(this.f757a);
    }
}
