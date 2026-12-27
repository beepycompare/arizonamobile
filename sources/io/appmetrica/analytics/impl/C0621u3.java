package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.network.NetworkClientWithCacheControl;
import io.appmetrica.analytics.networktasks.internal.CacheControlHttpsConnectionPerformer;
public final class C0621u3 implements CacheControlHttpsConnectionPerformer.Client {
    public final NetworkClientWithCacheControl f1230a;

    public C0621u3(NetworkClientWithCacheControl networkClientWithCacheControl) {
        this.f1230a = networkClientWithCacheControl;
    }

    @Override
    public final String getOldETag() {
        return this.f1230a.getETag();
    }

    @Override
    public final void onError() {
        this.f1230a.onError();
    }

    @Override
    public final void onNotModified() {
        this.f1230a.onNotModified();
    }

    @Override
    public final void onResponse(String str, byte[] bArr) {
        this.f1230a.onResponse(str, bArr);
    }
}
