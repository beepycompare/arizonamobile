package com.miami.game.core.play.country.fake;

import dagger.internal.Factory;
public final class FakePlayCountryResolver_Factory implements Factory<FakePlayCountryResolver> {
    @Override
    public FakePlayCountryResolver get() {
        return newInstance();
    }

    public static FakePlayCountryResolver_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static FakePlayCountryResolver newInstance() {
        return new FakePlayCountryResolver();
    }

    private static final class InstanceHolder {
        static final FakePlayCountryResolver_Factory INSTANCE = new FakePlayCountryResolver_Factory();

        private InstanceHolder() {
        }
    }
}
