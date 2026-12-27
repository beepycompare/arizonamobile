package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
public final class C0734yc implements LocationReceiverProviderFactory {
    public final C0760zc f1301a = new C0760zc();

    @Override
    public final LocationReceiverProvider getPassiveLocationReceiverProvider() {
        return this.f1301a;
    }
}
