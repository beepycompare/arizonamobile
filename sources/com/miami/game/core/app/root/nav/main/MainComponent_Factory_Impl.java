package com.miami.game.core.app.root.nav.main;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.core.app.root.nav.main.MainComponent;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;
public final class MainComponent_Factory_Impl implements MainComponent.Factory {
    private final C0083MainComponent_Factory delegateFactory;

    MainComponent_Factory_Impl(C0083MainComponent_Factory c0083MainComponent_Factory) {
        this.delegateFactory = c0083MainComponent_Factory;
    }

    @Override
    public MainComponent invoke(ComponentContext componentContext) {
        return this.delegateFactory.get(componentContext);
    }

    public static Provider<MainComponent.Factory> create(C0083MainComponent_Factory c0083MainComponent_Factory) {
        return InstanceFactory.create(new MainComponent_Factory_Impl(c0083MainComponent_Factory));
    }

    public static dagger.internal.Provider<MainComponent.Factory> createFactoryProvider(C0083MainComponent_Factory c0083MainComponent_Factory) {
        return InstanceFactory.create(new MainComponent_Factory_Impl(c0083MainComponent_Factory));
    }
}
