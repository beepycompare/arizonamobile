package io.appmetrica.analytics.impl;
public final class C0379kk implements InterfaceC0474ob {
    public final String f1073a;
    public final String b;

    public C0379kk(String str, String str2) {
        this.f1073a = str;
        this.b = str2;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.putAppEnvironmentValue(this.f1073a, this.b);
    }
}
