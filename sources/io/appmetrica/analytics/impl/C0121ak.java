package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class C0121ak implements InterfaceC0474ob {
    public final AdRevenue f897a;

    public C0121ak(AdRevenue adRevenue) {
        this.f897a = adRevenue;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportAdRevenue(this.f897a);
    }
}
