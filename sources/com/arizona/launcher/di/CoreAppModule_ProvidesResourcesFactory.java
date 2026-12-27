package com.arizona.launcher.di;

import android.content.Context;
import android.content.res.Resources;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
public final class CoreAppModule_ProvidesResourcesFactory implements Factory<Resources> {
    private final Provider<Context> contextProvider;

    private CoreAppModule_ProvidesResourcesFactory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override
    public Resources get() {
        return providesResources(this.contextProvider.get());
    }

    public static CoreAppModule_ProvidesResourcesFactory create(Provider<Context> contextProvider) {
        return new CoreAppModule_ProvidesResourcesFactory(contextProvider);
    }

    public static Resources providesResources(Context context) {
        return (Resources) Preconditions.checkNotNullFromProvides(CoreAppModule.INSTANCE.providesResources(context));
    }
}
