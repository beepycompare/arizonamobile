package com.miami.game.core.connection.resolver.data;

import dagger.internal.Factory;
public final class AvailabilityService_Factory implements Factory<AvailabilityService> {
    @Override
    public AvailabilityService get() {
        return newInstance();
    }

    public static AvailabilityService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AvailabilityService newInstance() {
        return new AvailabilityService();
    }

    private static final class InstanceHolder {
        static final AvailabilityService_Factory INSTANCE = new AvailabilityService_Factory();

        private InstanceHolder() {
        }
    }
}
