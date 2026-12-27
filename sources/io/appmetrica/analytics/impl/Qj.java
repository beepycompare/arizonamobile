package io.appmetrica.analytics.impl;
public final class Qj implements InterfaceC0474ob {
    public final String f739a;
    public final String b;
    public final Throwable c;

    public Qj(String str, String str2, Throwable th) {
        this.f739a = str;
        this.b = str2;
        this.c = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportError(this.f739a, this.b, this.c);
    }
}
