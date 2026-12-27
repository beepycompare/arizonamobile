package io.appmetrica.analytics.impl;
public final class C0276gk implements InterfaceC0474ob {
    public final String f1007a;
    public final byte[] b;

    public C0276gk(String str, byte[] bArr) {
        this.f1007a = str;
        this.b = bArr;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.setSessionExtra(this.f1007a, this.b);
    }
}
