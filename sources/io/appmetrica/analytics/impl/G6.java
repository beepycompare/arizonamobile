package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public final class G6 implements InterfaceC0503pe {
    public final SystemTimeProvider f563a = new SystemTimeProvider();

    public final long a(I0 i0) {
        long j = i0.e;
        return j > 0 ? j : this.f563a.currentTimeMillis();
    }
}
