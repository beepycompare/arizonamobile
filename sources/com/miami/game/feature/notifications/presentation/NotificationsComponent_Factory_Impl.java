package com.miami.game.feature.notifications.presentation;

import com.arkivanov.decompose.ComponentContext;
import com.miami.game.feature.notifications.presentation.NotificationsComponent;
import dagger.internal.InstanceFactory;
import javax.inject.Provider;
public final class NotificationsComponent_Factory_Impl implements NotificationsComponent.Factory {
    private final C0088NotificationsComponent_Factory delegateFactory;

    NotificationsComponent_Factory_Impl(C0088NotificationsComponent_Factory delegateFactory) {
        this.delegateFactory = delegateFactory;
    }

    @Override
    public NotificationsComponent invoke(ComponentContext componentContext) {
        return this.delegateFactory.get(componentContext);
    }

    public static Provider<NotificationsComponent.Factory> create(C0088NotificationsComponent_Factory delegateFactory) {
        return InstanceFactory.create(new NotificationsComponent_Factory_Impl(delegateFactory));
    }

    public static dagger.internal.Provider<NotificationsComponent.Factory> createFactoryProvider(C0088NotificationsComponent_Factory delegateFactory) {
        return InstanceFactory.create(new NotificationsComponent_Factory_Impl(delegateFactory));
    }
}
