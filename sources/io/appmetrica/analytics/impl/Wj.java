package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;
public final class Wj implements InterfaceC0474ob {
    public final Revenue f832a;

    public Wj(Revenue revenue) {
        this.f832a = revenue;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportRevenue(this.f832a);
    }
}
