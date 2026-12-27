package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
import java.util.List;
import java.util.concurrent.TimeUnit;
public final class Y5 implements Runnable {
    public final List f859a;
    public final IHandlerExecutor b = Na.k().w().a();
    public final WaitForActivationDelayBarrier c = Na.k().a();

    public Y5(List list) {
        this.f859a = list;
    }

    public static final void a(Y5 y5) {
        for (Runnable runnable : y5.f859a) {
            runnable.run();
        }
    }

    @Override
    public final void run() {
        this.c.subscribe(TimeUnit.SECONDS.toMillis(10L), this.b, new ActivationBarrierCallback() {
            @Override
            public final void onWaitFinished() {
                Y5.a(Y5.this);
            }
        });
    }
}
