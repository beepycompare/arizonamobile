package com.arizona.launcher.di;

import com.miami.game.core.build.config.BuildConfigRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
public final class CoreAppModule_ProvideBuildConfigRepositoryFactory implements Factory<BuildConfigRepository> {
    @Override
    public BuildConfigRepository get() {
        return provideBuildConfigRepository();
    }

    public static CoreAppModule_ProvideBuildConfigRepositoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static BuildConfigRepository provideBuildConfigRepository() {
        return (BuildConfigRepository) Preconditions.checkNotNullFromProvides(CoreAppModule.INSTANCE.provideBuildConfigRepository());
    }

    private static final class InstanceHolder {
        static final CoreAppModule_ProvideBuildConfigRepositoryFactory INSTANCE = new CoreAppModule_ProvideBuildConfigRepositoryFactory();

        private InstanceHolder() {
        }
    }
}
