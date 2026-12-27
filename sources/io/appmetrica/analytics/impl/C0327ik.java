package io.appmetrica.analytics.impl;

import java.util.Map;
public final class C0327ik implements InterfaceC0474ob {
    public final Map f1041a;

    public C0327ik(Map map) {
        this.f1041a = map;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportAnr(this.f1041a);
    }
}
