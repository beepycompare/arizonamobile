package com.miami.game.feature.select.server.ui;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.core.build.config.BuildConfigRepository;
import com.miami.game.core.server.ServersInteractor;
import dagger.internal.Provider;
public final class C0089SelectServerComponent_Factory {
    private final Provider<BuildConfigRepository> buildConfigProvider;
    private final Provider<ServersInteractor> serversInteractorProvider;

    private C0089SelectServerComponent_Factory(Provider<ServersInteractor> serversInteractorProvider, Provider<BuildConfigRepository> buildConfigProvider) {
        this.serversInteractorProvider = serversInteractorProvider;
        this.buildConfigProvider = buildConfigProvider;
    }

    public SelectServerComponent get(ComponentContext componentContext) {
        return newInstance(componentContext, this.serversInteractorProvider.get(), this.buildConfigProvider.get());
    }

    public static C0089SelectServerComponent_Factory create(Provider<ServersInteractor> serversInteractorProvider, Provider<BuildConfigRepository> buildConfigProvider) {
        return new C0089SelectServerComponent_Factory(serversInteractorProvider, buildConfigProvider);
    }

    public static SelectServerComponent newInstance(ComponentContext componentContext, ServersInteractor serversInteractor, BuildConfigRepository buildConfig) {
        return new SelectServerComponent(componentContext, serversInteractor, buildConfig);
    }
}
