package com.arizona.launcher.di;

import com.arizona.launcher.data.repository.SecondaryUpdateApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
public final class UpdateApiModule_ProvideSecondaryApiFactory implements Factory<SecondaryUpdateApi> {
    private final UpdateApiModule module;

    private UpdateApiModule_ProvideSecondaryApiFactory(UpdateApiModule module) {
        this.module = module;
    }

    @Override
    public SecondaryUpdateApi get() {
        return provideSecondaryApi(this.module);
    }

    public static UpdateApiModule_ProvideSecondaryApiFactory create(UpdateApiModule module) {
        return new UpdateApiModule_ProvideSecondaryApiFactory(module);
    }

    public static SecondaryUpdateApi provideSecondaryApi(UpdateApiModule instance) {
        return (SecondaryUpdateApi) Preconditions.checkNotNullFromProvides(instance.provideSecondaryApi());
    }
}
