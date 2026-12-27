package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
public final class b implements Runnable {
    public final WaitForActivationDelayBarrier.ActivationBarrierHelper f383a;

    public b(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper) {
        this.f383a = activationBarrierHelper;
    }

    @Override
    public final void run() {
        a aVar;
        aVar = this.f383a.b;
        aVar.b.f381a = true;
        aVar.f382a.run();
    }
}
