package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
public final class m implements Runnable {
    public final ActivationBarrierCallback f351a;

    public m(ActivationBarrierCallback activationBarrierCallback) {
        this.f351a = activationBarrierCallback;
    }

    @Override
    public final void run() {
        this.f351a.onWaitFinished();
    }
}
