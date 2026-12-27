package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.network.NetworkClientWithCacheControl;
import io.appmetrica.analytics.networktasks.internal.CacheControlHttpsConnectionPerformer;
public final class C0621u3 implements CacheControlHttpsConnectionPerformer.Client {
    public final NetworkClientWithCacheControl f1227a;

    public C0621u3(NetworkClientWithCacheControl networkClientWithCacheControl) {
        this.f1227a = networkClientWithCacheControl;
    }

    @Override
    public final String getOldETag() {
        return this.f1227a.getETag();
    }

    @Override
    public final void onError() {
        this.f1227a.onError();
    }

    @Override
    public final void onNotModified() {
        this.f1227a.onNotModified();
    }

    @Override
    public final void onResponse(String str, byte[] bArr) {
        this.f1227a.onResponse(str, bArr);
    }
}
