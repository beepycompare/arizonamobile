package io.appmetrica.analytics.impl;

import android.os.HandlerThread;
import io.appmetrica.analytics.coreapi.internal.executors.IInterruptionSafeThread;
public final class Eb extends HandlerThread implements IInterruptionSafeThread {
    public volatile boolean f533a;

    public Eb(String str) {
        super(str);
        this.f533a = true;
    }

    @Override
    public final synchronized boolean isRunning() {
        return this.f533a;
    }

    @Override
    public final synchronized void stopRunning() {
        this.f533a = false;
        interrupt();
    }
}
