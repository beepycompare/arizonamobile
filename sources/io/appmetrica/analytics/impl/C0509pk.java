package io.appmetrica.analytics.impl;

import java.util.Map;
public final class C0509pk implements InterfaceC0474ob {
    public final String f1154a;
    public final Map b;

    public C0509pk(String str, Map map) {
        this.f1154a = str;
        this.b = map;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportEvent(this.f1154a, this.b);
    }
}
