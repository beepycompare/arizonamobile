package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.atomic.AtomicLong;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
public final class C0251fl {
    public final C0442n5 f988a;
    public final C0769zl b;
    public final C0328il c;
    public long d;
    public long e;
    public long f;
    public AtomicLong g;
    public boolean h;
    public long i;
    public long j;
    public boolean k;
    public final SystemTimeProvider l;

    public C0251fl(C0442n5 c0442n5, C0769zl c0769zl, C0328il c0328il, SystemTimeProvider systemTimeProvider) {
        this.f988a = c0442n5;
        this.b = c0769zl;
        this.c = c0328il;
        this.l = systemTimeProvider;
        a();
    }

    public final void a() {
        C0328il c0328il = this.c;
        long elapsedRealtime = this.l.elapsedRealtime();
        Long l = c0328il.c;
        if (l != null) {
            elapsedRealtime = l.longValue();
        }
        this.e = elapsedRealtime;
        C0328il c0328il2 = this.c;
        long currentTimeMillis = this.l.currentTimeMillis();
        Long l2 = c0328il2.d;
        if (l2 != null) {
            currentTimeMillis = l2.longValue();
        }
        this.f = currentTimeMillis;
        Long l3 = this.c.b;
        this.d = l3 == null ? -1L : l3.longValue();
        Long l4 = this.c.f;
        this.g = new AtomicLong(l4 == null ? 0L : l4.longValue());
        Boolean bool = this.c.g;
        this.h = bool == null ? true : bool.booleanValue();
        Long l5 = this.c.h;
        long longValue = l5 != null ? l5.longValue() : 0L;
        this.i = longValue;
        C0328il c0328il3 = this.c;
        long j = longValue - this.e;
        Long l6 = c0328il3.i;
        if (l6 != null) {
            j = l6.longValue();
        }
        this.j = j;
        Boolean bool2 = this.c.j;
        this.k = bool2 == null ? false : bool2.booleanValue();
    }

    public final synchronized void b() {
        this.k = true;
        C0769zl c0769zl = this.b;
        c0769zl.a(C0769zl.k, Boolean.TRUE);
        c0769zl.a();
    }

    public final String toString() {
        return "Session{id=" + this.d + ", creationTime=" + this.e + ", sessionCreationCurrentTimeMillis=" + this.f + ", currentReportId=" + this.g + ", sessionRequestParams=null, sleepStart=" + this.i + ", aliveNeeded=" + this.h + ", crashedSession=" + this.k + AbstractJsonLexerKt.END_OBJ;
    }
}
