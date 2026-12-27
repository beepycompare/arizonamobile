package io.appmetrica.analytics.impl;
public final class C0483ok implements InterfaceC0474ob {
    public final String f1142a;
    public final String b;

    public C0483ok(String str, String str2) {
        this.f1142a = str;
        this.b = str2;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportEvent(this.f1142a, this.b);
    }
}
