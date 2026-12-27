package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.network.NetworkClientWithCacheControl;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.networktasks.internal.CacheControlHttpsConnectionPerformer;
public final class Xl implements SimpleNetworkApi {
    public final CacheControlHttpsConnectionPerformer f849a = new CacheControlHttpsConnectionPerformer(((C0175cm) Na.k().z()).getSslSocketFactory());

    @Override
    public final void performRequestWithCacheControl(String str, NetworkClientWithCacheControl networkClientWithCacheControl) {
        this.f849a.performConnection(str, new C0621u3(networkClientWithCacheControl));
    }
}
