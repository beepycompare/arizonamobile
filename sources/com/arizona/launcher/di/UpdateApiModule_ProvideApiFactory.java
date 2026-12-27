package com.arizona.launcher.di;

import com.arizona.launcher.data.repository.UpdateApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
public final class UpdateApiModule_ProvideApiFactory implements Factory<UpdateApi> {
    private final UpdateApiModule module;

    private UpdateApiModule_ProvideApiFactory(UpdateApiModule module) {
        this.module = module;
    }

    @Override
    public UpdateApi get() {
        return provideApi(this.module);
    }

    public static UpdateApiModule_ProvideApiFactory create(UpdateApiModule module) {
        return new UpdateApiModule_ProvideApiFactory(module);
    }

    public static UpdateApi provideApi(UpdateApiModule instance) {
        return (UpdateApi) Preconditions.checkNotNullFromProvides(instance.provideApi());
    }
}
