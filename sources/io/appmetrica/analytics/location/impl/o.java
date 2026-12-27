package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
public final class o implements LocationReceiverProviderFactory {
    public final q f1344a;

    public o(q qVar) {
        this.f1344a = qVar;
    }

    public final q a() {
        return this.f1344a;
    }

    @Override
    public final LocationReceiverProvider getPassiveLocationReceiverProvider() {
        return this.f1344a;
    }
}
