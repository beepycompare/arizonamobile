package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public final class C0602ta implements D6 {
    public final SystemTimeProvider f1220a = new SystemTimeProvider();

    public final long a(Lb lb) {
        long j = lb.k;
        return j > 0 ? j : this.f1220a.currentTimeMillis();
    }
}
