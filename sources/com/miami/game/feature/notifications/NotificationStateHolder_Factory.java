package com.miami.game.feature.notifications;

import dagger.internal.Factory;
public final class NotificationStateHolder_Factory implements Factory<NotificationStateHolder> {
    @Override
    public NotificationStateHolder get() {
        return newInstance();
    }

    public static NotificationStateHolder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NotificationStateHolder newInstance() {
        return new NotificationStateHolder();
    }

    private static final class InstanceHolder {
        static final NotificationStateHolder_Factory INSTANCE = new NotificationStateHolder_Factory();

        private InstanceHolder() {
        }
    }
}
