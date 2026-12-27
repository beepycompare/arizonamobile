package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public final class C0648v4 {
    public final SystemTimeProvider f1246a;

    public C0648v4() {
        this(new SystemTimeProvider());
    }

    public final void a() {
        this.f1246a.elapsedRealtime();
    }

    public C0648v4(SystemTimeProvider systemTimeProvider) {
        this.f1246a = systemTimeProvider;
    }
}
