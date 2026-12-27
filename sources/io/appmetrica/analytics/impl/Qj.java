package io.appmetrica.analytics.impl;
public final class Qj implements InterfaceC0474ob {
    public final String f742a;
    public final String b;
    public final Throwable c;

    public Qj(String str, String str2, Throwable th) {
        this.f742a = str;
        this.b = str2;
        this.c = th;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportError(this.f742a, this.b, this.c);
    }
}
