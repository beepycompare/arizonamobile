package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.connection.RealConnection;
public final class C0665vl {
    public final C0442n5 f1258a;
    public final C0416m5 b;
    public final InterfaceC0577sb c;
    public final InterfaceC0577sb d;
    public final InterfaceC0577sb e;
    public C0251fl f;
    public int g = 0;
    public Long h = null;

    public C0665vl(C0442n5 c0442n5, C0416m5 c0416m5, Ea ea, M2 m2, C0613tl c0613tl) {
        this.f1258a = c0442n5;
        this.b = c0416m5;
        this.c = ea;
        this.d = m2;
        this.e = c0613tl;
    }

    public final synchronized long a() {
        Long l;
        l = this.h;
        return l != null ? l.longValue() : RealConnection.IDLE_CONNECTION_HEALTHY_NS;
    }

    public final synchronized C0251fl b(C0236f6 c0236f6) {
        d(c0236f6);
        if (this.g != 1 && !a(this.f, c0236f6)) {
            this.g = 1;
            this.f = null;
        }
        int a2 = AbstractC0161c8.a(this.g);
        if (a2 == 1) {
            C0251fl c0251fl = this.f;
            long j = c0236f6.i;
            c0251fl.i = j;
            C0769zl c0769zl = c0251fl.b;
            c0769zl.a(C0769zl.d, Long.valueOf(j));
            c0769zl.a();
            return this.f;
        } else if (a2 != 2) {
            this.f1258a.m.info("Start background session", new Object[0]);
            this.g = 2;
            long j2 = c0236f6.i;
            C0251fl a3 = this.d.a(new C0277gl(j2, c0236f6.j, null));
            a(a3.d);
            if (this.f1258a.t.c()) {
                C0416m5 c0416m5 = this.b;
                c0416m5.f1099a.n.a(C0236f6.a(c0236f6, Na.I.i()), a(a3, c0236f6.i));
            } else {
                int i = c0236f6.d;
                Db db = Db.EVENT_TYPE_UNDEFINED;
                if (i == 6145) {
                    C0416m5 c0416m52 = this.b;
                    c0416m52.f1099a.n.a(c0236f6, a(a3, j2));
                    C0416m5 c0416m53 = this.b;
                    c0416m53.f1099a.n.a(C0236f6.a(c0236f6, Na.I.i()), a(a3, j2));
                }
            }
            this.f = a3;
            return a3;
        } else {
            return this.f;
        }
    }

    public final synchronized void c(C0236f6 c0236f6) {
        d(c0236f6);
        int a2 = AbstractC0161c8.a(this.g);
        if (a2 == 0) {
            this.f = a(c0236f6);
        } else if (a2 == 1) {
            b(this.f, c0236f6);
            this.f = a(c0236f6);
        } else if (a2 == 2) {
            if (a(this.f, c0236f6)) {
                C0251fl c0251fl = this.f;
                long j = c0236f6.i;
                c0251fl.i = j;
                C0769zl c0769zl = c0251fl.b;
                c0769zl.a(C0769zl.d, Long.valueOf(j));
                c0769zl.a();
            } else {
                this.f = a(c0236f6);
            }
        }
    }

    public final void d(C0236f6 c0236f6) {
        if (this.g == 0) {
            C0251fl a2 = this.c.a();
            if (a2 != null) {
                a(a2.d);
            }
            if (a(a2, c0236f6)) {
                this.f = a2;
                this.g = 3;
                return;
            }
            C0251fl a3 = this.d.a();
            if (a3 != null) {
                a(a3.d);
            }
            if (a(a3, c0236f6)) {
                this.f = a3;
                this.g = 2;
                return;
            }
            this.f = null;
            this.g = 1;
        }
    }

    public final void a(long j) {
        Long l = this.h;
        if (l == null || j < l.longValue()) {
            this.h = Long.valueOf(j);
        }
    }

    public final C0251fl a(C0236f6 c0236f6) {
        this.f1258a.m.info("Start foreground session", new Object[0]);
        long j = c0236f6.i;
        C0251fl a2 = this.c.a(new C0277gl(j, c0236f6.j, null));
        a(a2.d);
        this.g = 3;
        ((A5) this.f1258a.p).e();
        C0416m5 c0416m5 = this.b;
        c0416m5.f1099a.n.a(C0236f6.a(c0236f6, Na.I.i()), a(a2, j));
        return a2;
    }

    public final boolean a(C0251fl c0251fl, C0236f6 c0236f6) {
        boolean z;
        boolean z2;
        if (c0251fl == null) {
            return false;
        }
        long j = c0236f6.i;
        long j2 = c0251fl.d;
        boolean z3 = j2 >= 0;
        C0691wl a2 = c0251fl.f991a.e.a(j2, c0251fl.c.f1045a);
        if (a2 == null) {
            z = false;
            break;
        }
        Eh eh = (Eh) c0251fl.f991a.k.a();
        Boolean[] boolArr = new Boolean[7];
        boolArr[0] = Boolean.valueOf(Intrinsics.areEqual(eh.getAnalyticsSdkVersionName(), a2.n));
        boolArr[1] = Boolean.valueOf(Intrinsics.areEqual(eh.getAnalyticsSdkBuildNumber(), a2.o));
        boolArr[2] = Boolean.valueOf(Intrinsics.areEqual(eh.getAppVersion(), a2.d));
        boolArr[3] = Boolean.valueOf(Intrinsics.areEqual(eh.getAppBuildNumber(), a2.e));
        boolArr[4] = Boolean.valueOf(Intrinsics.areEqual(eh.getOsVersion(), a2.g));
        boolArr[5] = Boolean.valueOf(a2.h == eh.getOsApiLevel());
        boolArr[6] = Boolean.valueOf(a2.m == eh.r);
        List<Boolean> listOf = CollectionsKt.listOf((Object[]) boolArr);
        if (!(listOf instanceof Collection) || !listOf.isEmpty()) {
            for (Boolean bool : listOf) {
                if (!bool.booleanValue()) {
                    z = false;
                    break;
                }
            }
        }
        z = true;
        long elapsedRealtime = c0251fl.l.elapsedRealtime();
        long j3 = c0251fl.i;
        boolean z4 = elapsedRealtime < j3;
        long j4 = j - j3;
        long j5 = j - c0251fl.e;
        if (!z4) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            C0328il c0328il = c0251fl.c;
            int i = ((Eh) c0251fl.f991a.k.a()).f;
            Integer num = c0328il.e;
            if (num != null) {
                i = num.intValue();
            }
            if (j4 < timeUnit.toMillis(i) && j5 < timeUnit.toMillis(AbstractC0354jl.f1061a)) {
                z2 = false;
                if (z3 || !z || z2 || c0251fl.k) {
                    b(c0251fl, c0236f6);
                    return false;
                }
                return true;
            }
        }
        z2 = true;
        if (z3) {
        }
        b(c0251fl, c0236f6);
        return false;
    }

    public final void b(C0251fl c0251fl, C0236f6 c0236f6) {
        if (c0251fl.h && c0251fl.d > 0) {
            C0416m5 c0416m5 = this.b;
            C0236f6 a2 = C0236f6.a(c0236f6, Db.EVENT_TYPE_ALIVE);
            C0743yl c0743yl = new C0743yl();
            c0743yl.f1307a = c0251fl.d;
            c0743yl.d = c0251fl.c.f1045a;
            long andIncrement = c0251fl.g.getAndIncrement();
            C0769zl c0769zl = c0251fl.b;
            c0769zl.a(C0769zl.g, Long.valueOf(c0251fl.g.get()));
            c0769zl.a();
            c0743yl.b = andIncrement;
            c0743yl.c = TimeUnit.MILLISECONDS.toSeconds(Math.max(c0251fl.i - c0251fl.e, c0251fl.j));
            c0416m5.f1099a.n.a(a2, c0743yl);
            if (c0251fl.h) {
                c0251fl.h = false;
                C0769zl c0769zl2 = c0251fl.b;
                c0769zl2.a(C0769zl.j, Boolean.FALSE);
                c0769zl2.a();
            }
        }
        PublicLogger publicLogger = this.f1258a.m;
        int ordinal = c0251fl.c.f1045a.ordinal();
        if (ordinal == 0) {
            publicLogger.info("Finish foreground session", new Object[0]);
        } else if (ordinal == 1) {
            publicLogger.info("Finish background session", new Object[0]);
        }
        synchronized (c0251fl) {
            C0769zl c0769zl3 = c0251fl.b;
            c0769zl3.getClass();
            c0769zl3.c = new Hb();
            c0769zl3.a();
        }
    }

    public static C0743yl a(C0251fl c0251fl, long j) {
        C0743yl c0743yl = new C0743yl();
        c0743yl.f1307a = c0251fl.d;
        long andIncrement = c0251fl.g.getAndIncrement();
        C0769zl c0769zl = c0251fl.b;
        c0769zl.a(C0769zl.g, Long.valueOf(c0251fl.g.get()));
        c0769zl.a();
        c0743yl.b = andIncrement;
        C0769zl c0769zl2 = c0251fl.b;
        long j2 = j - c0251fl.e;
        c0251fl.j = j2;
        c0769zl2.a(C0769zl.e, Long.valueOf(j2));
        c0769zl2.a();
        c0743yl.c = TimeUnit.MILLISECONDS.toSeconds(c0251fl.j);
        c0743yl.d = c0251fl.c.f1045a;
        return c0743yl;
    }
}
