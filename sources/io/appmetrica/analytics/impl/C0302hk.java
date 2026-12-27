package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class C0302hk implements InterfaceC0474ob {
    public final AdRevenue f1024a;
    public final boolean b;

    public C0302hk(AdRevenue adRevenue, boolean z) {
        this.f1024a = adRevenue;
        this.b = z;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportAdRevenue(this.f1024a, this.b);
    }
}
