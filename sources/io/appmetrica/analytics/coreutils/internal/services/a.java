package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
public final class a implements ActivationBarrierCallback {
    public final Runnable f379a;
    public final WaitForActivationDelayBarrier.ActivationBarrierHelper b;

    public a(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper, Runnable runnable) {
        this.b = activationBarrierHelper;
        this.f379a = runnable;
    }

    @Override
    public final void onWaitFinished() {
        this.b.f378a = true;
        this.f379a.run();
    }
}
