package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleObserver;
public final class Ad implements ModuleServiceLifecycleController {
    public final W1 f461a;

    public Ad(W1 w1) {
        this.f461a = w1;
    }

    public static final void a(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onFirstClientConnected();
    }

    public static final void b(ModuleServiceLifecycleObserver moduleServiceLifecycleObserver, Intent intent) {
        moduleServiceLifecycleObserver.onAllClientsDisconnected();
    }

    @Override
    public final void registerObserver(final ModuleServiceLifecycleObserver moduleServiceLifecycleObserver) {
        this.f461a.b(new V1() {
            @Override
            public final void a(Intent intent) {
                Ad.a(ModuleServiceLifecycleObserver.this, intent);
            }
        });
        this.f461a.a(new V1() {
            @Override
            public final void a(Intent intent) {
                Ad.b(ModuleServiceLifecycleObserver.this, intent);
            }
        });
    }
}
