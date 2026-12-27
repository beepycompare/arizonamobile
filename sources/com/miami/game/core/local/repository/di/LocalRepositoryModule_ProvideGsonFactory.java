package com.miami.game.core.local.repository.di;

import com.google.gson.Gson;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
public final class LocalRepositoryModule_ProvideGsonFactory implements Factory<Gson> {
    @Override
    public Gson get() {
        return provideGson();
    }

    public static LocalRepositoryModule_ProvideGsonFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Gson provideGson() {
        return (Gson) Preconditions.checkNotNullFromProvides(LocalRepositoryModule.INSTANCE.provideGson());
    }

    private static final class InstanceHolder {
        static final LocalRepositoryModule_ProvideGsonFactory INSTANCE = new LocalRepositoryModule_ProvideGsonFactory();

        private InstanceHolder() {
        }
    }
}
