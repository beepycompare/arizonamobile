package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;
public final class Xj implements InterfaceC0474ob {
    public final ECommerceEvent f847a;

    public Xj(ECommerceEvent eCommerceEvent) {
        this.f847a = eCommerceEvent;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportECommerce(this.f847a);
    }
}
