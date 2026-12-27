package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
public final class C0133b6 extends BaseRequestConfig.DataSource {
    public final Hm f909a;
    public final SdkEnvironmentProvider b;

    public C0133b6(Hm hm, SdkEnvironmentProvider sdkEnvironmentProvider, PlatformIdentifiers platformIdentifiers, Object obj) {
        super(new SdkIdentifiers(hm.c(), hm.a(), hm.b()), sdkEnvironmentProvider, platformIdentifiers, obj);
        this.f909a = hm;
        this.b = sdkEnvironmentProvider;
    }
}
