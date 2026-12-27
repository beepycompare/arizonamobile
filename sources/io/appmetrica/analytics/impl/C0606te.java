package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.io.SslSocketFactoryProvider;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
public final class C0606te implements ServiceNetworkContext {
    public final C0649v5 f1220a;
    public final String b = new Fo().a();
    public final Xl c = new Xl();

    public C0606te(Context context) {
        this.f1220a = new C0649v5(new F5(context), new Ji(Na.k().h()));
    }

    @Override
    public final IExecutionPolicy getExecutionPolicy() {
        return this.f1220a;
    }

    @Override
    public final SimpleNetworkApi getNetworkApi() {
        return this.c;
    }

    @Override
    public final SslSocketFactoryProvider getSslSocketFactoryProvider() {
        return Na.I.z();
    }

    @Override
    public final String getUserAgent() {
        return this.b;
    }
}
