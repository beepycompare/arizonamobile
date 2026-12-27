package com.miami.game.core.files;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Provider;
public final class AndroidFiles_Factory implements Factory<AndroidFiles> {
    private final Provider<Context> applicationContextProvider;

    private AndroidFiles_Factory(Provider<Context> provider) {
        this.applicationContextProvider = provider;
    }

    @Override
    public AndroidFiles get() {
        return newInstance(this.applicationContextProvider.get());
    }

    public static AndroidFiles_Factory create(Provider<Context> provider) {
        return new AndroidFiles_Factory(provider);
    }

    public static AndroidFiles newInstance(Context context) {
        return new AndroidFiles(context);
    }
}
