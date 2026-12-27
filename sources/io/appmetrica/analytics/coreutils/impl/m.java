package io.appmetrica.analytics.coreutils.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
public final class m implements Runnable {
    public final ActivationBarrierCallback f354a;

    public m(ActivationBarrierCallback activationBarrierCallback) {
        this.f354a = activationBarrierCallback;
    }

    @Override
    public final void run() {
        this.f354a.onWaitFinished();
    }
}
