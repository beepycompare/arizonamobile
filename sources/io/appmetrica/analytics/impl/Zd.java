package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
public final class Zd implements ThreadFactory {
    public static final AtomicInteger f878a = new AtomicInteger(0);

    @Override
    public final Thread newThread(Runnable runnable) {
        return new InterruptionSafeThread(runnable, "null-" + f878a.incrementAndGet());
    }
}
