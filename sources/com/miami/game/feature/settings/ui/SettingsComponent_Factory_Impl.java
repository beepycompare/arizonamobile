package com.miami.game.feature.settings.ui;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.feature.settings.ui.SettingsComponent;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;
public final class SettingsComponent_Factory_Impl implements SettingsComponent.Factory {
    private final C0090SettingsComponent_Factory delegateFactory;

    SettingsComponent_Factory_Impl(C0090SettingsComponent_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override
    public SettingsComponent invoke(ComponentContext componentContext) {
        return this.delegateFactory.get(componentContext);
    }

    public static Provider<SettingsComponent.Factory> create(C0090SettingsComponent_Factory delegateFactory) {
        return InstanceFactory.create(new SettingsComponent_Factory_Impl(delegateFactory));
    }

    public static dagger.internal.Provider<SettingsComponent.Factory> createFactoryProvider(C0090SettingsComponent_Factory delegateFactory) {
        return InstanceFactory.create(new SettingsComponent_Factory_Impl(delegateFactory));
    }
}
