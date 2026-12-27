package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig;
public final class C0441n4 implements ModuleServiceConfig {
    public final SdkIdentifiers f1115a;
    public final Object b;

    public C0441n4(SdkIdentifiers sdkIdentifiers, Object obj) {
        this.f1115a = sdkIdentifiers;
        this.b = obj;
    }

    @Override
    public final Object getFeaturesConfig() {
        return this.b;
    }

    @Override
    public final SdkIdentifiers getIdentifiers() {
        return this.f1115a;
    }
}
