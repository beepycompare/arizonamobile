package com.miami.game.core.api.network.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.OkHttpClient;
public final class NetworkApiModule_ProvideOkHttpClientFactory implements Factory<OkHttpClient> {
    @Override
    public OkHttpClient get() {
        return provideOkHttpClient();
    }

    public static NetworkApiModule_ProvideOkHttpClientFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OkHttpClient provideOkHttpClient() {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(NetworkApiModule.INSTANCE.provideOkHttpClient());
    }

    private static final class InstanceHolder {
        static final NetworkApiModule_ProvideOkHttpClientFactory INSTANCE = new NetworkApiModule_ProvideOkHttpClientFactory();

        private InstanceHolder() {
        }
    }
}
