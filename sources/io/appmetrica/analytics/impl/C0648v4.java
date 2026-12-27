package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
public final class C0648v4 {
    public final SystemTimeProvider f1249a;

    public C0648v4() {
        this(new SystemTimeProvider());
    }

    public final void a() {
        this.f1249a.elapsedRealtime();
    }

    public C0648v4(SystemTimeProvider systemTimeProvider) {
        this.f1249a = systemTimeProvider;
    }
}
