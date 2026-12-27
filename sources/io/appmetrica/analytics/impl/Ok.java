package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public final class Ok {
    public final SystemTimeProvider f714a;
    public final long b;

    public Ok() {
        SystemTimeProvider systemTimeProvider = new SystemTimeProvider();
        this.f714a = systemTimeProvider;
        this.b = systemTimeProvider.currentTimeMillis();
    }
}
