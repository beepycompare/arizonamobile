package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.TimeUnit;
public final class C0768zk {
    public volatile long f1324a;
    public C0763zf b;
    public TimeProvider c;

    public static C0768zk c() {
        return AbstractC0742yk.f1303a;
    }

    public final synchronized long a() {
        return (System.currentTimeMillis() / 1000) + this.f1324a;
    }

    public final synchronized void b() {
        this.b.d(false);
    }

    public final synchronized long d() {
        return this.f1324a;
    }

    public final synchronized void e() {
        a(Na.I.y(), new SystemTimeProvider());
    }

    public final synchronized boolean f() {
        return this.b.b(true);
    }

    public final synchronized void a(long j, Long l) {
        this.f1324a = (j - this.c.currentTimeMillis()) / 1000;
        boolean z = true;
        if (this.b.b(true)) {
            if (l != null) {
                long abs = Math.abs(j - this.c.currentTimeMillis());
                C0763zf c0763zf = this.b;
                if (abs <= TimeUnit.SECONDS.toMillis(l.longValue())) {
                    z = false;
                }
                c0763zf.d(z);
            } else {
                this.b.d(false);
            }
        }
        this.b.b(this.f1324a);
    }

    public final void a(C0763zf c0763zf, TimeProvider timeProvider) {
        this.b = c0763zf;
        this.f1324a = c0763zf.a(0);
        this.c = timeProvider;
    }
}
