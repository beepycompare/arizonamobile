package com.miami.game.feature.select.server.ui;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.feature.select.server.ui.SelectServerComponent;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;
public final class SelectServerComponent_Factory_Impl implements SelectServerComponent.Factory {
    private final C0089SelectServerComponent_Factory delegateFactory;

    SelectServerComponent_Factory_Impl(C0089SelectServerComponent_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override
    public SelectServerComponent invoke(ComponentContext componentContext) {
        return this.delegateFactory.get(componentContext);
    }

    public static Provider<SelectServerComponent.Factory> create(C0089SelectServerComponent_Factory delegateFactory) {
        return InstanceFactory.create(new SelectServerComponent_Factory_Impl(delegateFactory));
    }

    public static dagger.internal.Provider<SelectServerComponent.Factory> createFactoryProvider(C0089SelectServerComponent_Factory delegateFactory) {
        return InstanceFactory.create(new SelectServerComponent_Factory_Impl(delegateFactory));
    }
}
