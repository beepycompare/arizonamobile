package io.appmetrica.analytics.impl;
public final class An extends K4 {
    public final InterfaceC0487oo g;

    public An(String str, String str2, InterfaceC0487oo interfaceC0487oo, Vo vo, W2 w2) {
        super(0, str, str2, vo, w2);
        this.g = interfaceC0487oo;
    }

    @Override
    public final void a(Io io2) {
        String str = (String) this.g.a((String) this.f);
        io2.d.f641a = str == null ? new byte[0] : str.getBytes();
    }

    public final InterfaceC0487oo h() {
        return this.g;
    }
}
