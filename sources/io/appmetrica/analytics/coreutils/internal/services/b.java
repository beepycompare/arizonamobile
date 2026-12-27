package io.appmetrica.analytics.coreutils.internal.services;

import io.appmetrica.analytics.coreutils.internal.services.WaitForActivationDelayBarrier;
public final class b implements Runnable {
    public final WaitForActivationDelayBarrier.ActivationBarrierHelper f380a;

    public b(WaitForActivationDelayBarrier.ActivationBarrierHelper activationBarrierHelper) {
        this.f380a = activationBarrierHelper;
    }

    @Override
    public final void run() {
        a aVar;
        aVar = this.f380a.b;
        aVar.b.f378a = true;
        aVar.f379a.run();
    }
}
