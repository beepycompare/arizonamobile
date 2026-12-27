package com.arizona.launcher.data.rx;

import dagger.internal.Factory;
public final class SchedulersFacade_Factory implements Factory<SchedulersFacade> {
    @Override
    public SchedulersFacade get() {
        return newInstance();
    }

    public static SchedulersFacade_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SchedulersFacade newInstance() {
        return new SchedulersFacade();
    }

    private static final class InstanceHolder {
        static final SchedulersFacade_Factory INSTANCE = new SchedulersFacade_Factory();

        private InstanceHolder() {
        }
    }
}
