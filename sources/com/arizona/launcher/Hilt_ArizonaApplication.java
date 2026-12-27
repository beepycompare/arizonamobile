package com.arizona.launcher;

import android.app.Application;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.android.internal.managers.ComponentSupplier;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;
public abstract class Hilt_ArizonaApplication extends Application implements GeneratedComponentManagerHolder {
    private boolean injected = false;
    private final ApplicationComponentManager componentManager = new ApplicationComponentManager(new ComponentSupplier() {
        @Override
        public Object get() {
            return DaggerArizonaApplication_HiltComponents_SingletonC.builder().applicationContextModule(new ApplicationContextModule(Hilt_ArizonaApplication.this)).build();
        }
    });

    @Override
    public final ApplicationComponentManager componentManager() {
        return this.componentManager;
    }

    @Override
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override
    public void onCreate() {
        hiltInternalInject();
        super.onCreate();
    }

    protected void hiltInternalInject() {
        if (this.injected) {
            return;
        }
        this.injected = true;
        ((ArizonaApplication_GeneratedInjector) generatedComponent()).injectArizonaApplication((ArizonaApplication) UnsafeCasts.unsafeCast(this));
    }
}
