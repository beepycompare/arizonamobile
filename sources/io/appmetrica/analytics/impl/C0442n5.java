package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
public class C0442n5 implements InterfaceC0448nb, InterfaceC0267gb, Dh {
    public final Context f1113a;
    public final C0261g5 b;
    public final C0685wf c;
    public final C0763zf d;
    public final C0160c7 e;
    public final Ni f;
    public final C0549r9 g;
    public final C0385l0 h;
    public final C0411m0 i;
    public final C0665vl j;
    public final C0273gh k;
    public final C0265g9 l;
    public final PublicLogger m;
    public final E9 n;
    public final C0313i5 o;
    public final K9 p;
    public final D3 q;
    public final TimePassedChecker r;
    public final Tf s;
    public final ap t;
    public final C0432ml u;
    public final C2 v;

    public C0442n5(Context context, Hm hm, C0261g5 c0261g5, F4 f4, Bh bh, AbstractC0390l5 abstractC0390l5) {
        this(context, c0261g5, new C0411m0(), new TimePassedChecker(), new C0571s5(context, c0261g5, f4, abstractC0390l5, hm, bh, Na.k().w().d(), PackageManagerUtils.getAppVersionCodeInt(context), Na.k().l(), new C0235f5()), f4);
    }

    public final boolean A() {
        Eh eh = (Eh) this.k.a();
        return eh.n && this.r.didTimePassSeconds(this.n.k, eh.t, "should force send permissions");
    }

    public final boolean B() {
        Hm hm;
        Tf tf = this.s;
        tf.h.a(tf.f1013a);
        boolean z = ((Qf) tf.c()).d;
        C0273gh c0273gh = this.k;
        synchronized (c0273gh) {
            hm = c0273gh.c.f906a;
        }
        return !(z && hm.q);
    }

    @Override
    public final void a(EnumC0407lm enumC0407lm, Hm hm) {
    }

    public final void b(C0236f6 c0236f6) {
        this.h.a(c0236f6.f);
        C0359k0 a2 = this.h.a();
        C0411m0 c0411m0 = this.i;
        C0685wf c0685wf = this.c;
        synchronized (c0411m0) {
            if (a2.b > c0685wf.d().b) {
                c0685wf.a(a2);
                this.m.info("Save new app environment for %s. Value: %s", this.b, a2.f1063a);
            }
        }
    }

    @Override
    public final void c() {
        bp bpVar = this.t.f898a;
        bp.a(bpVar.f918a);
        bp.a(bpVar.b);
        this.e.j.b.flushAsync();
    }

    public final void d() {
        C0385l0 c0385l0 = this.h;
        synchronized (c0385l0) {
            c0385l0.f1076a = new C0269gd();
        }
        this.i.a(this.h.a(), this.c);
    }

    public final synchronized void e() {
        ((A5) this.p).d();
    }

    public final C2 f() {
        return this.v;
    }

    public final D3 g() {
        return this.q;
    }

    @Override
    public final Context getContext() {
        return this.f1113a;
    }

    public final C0685wf h() {
        return this.c;
    }

    public final C0160c7 i() {
        return this.e;
    }

    public final C0265g9 j() {
        return this.l;
    }

    public final C0549r9 k() {
        return this.g;
    }

    public final E9 l() {
        return this.n;
    }

    public final K9 m() {
        return this.p;
    }

    public final Eh n() {
        return (Eh) this.k.a();
    }

    public final String o() {
        return this.c.j();
    }

    public final PublicLogger p() {
        return this.m;
    }

    public final C0763zf q() {
        return this.d;
    }

    public final C0432ml r() {
        return this.u;
    }

    public final C0665vl s() {
        return this.j;
    }

    public final Hm t() {
        Hm hm;
        C0273gh c0273gh = this.k;
        synchronized (c0273gh) {
            hm = c0273gh.c.f906a;
        }
        return hm;
    }

    public final ap u() {
        return this.t;
    }

    public final void v() {
        E9 e9 = this.n;
        int i = e9.j;
        e9.l = i;
        e9.f529a.a(i);
    }

    public final void w() {
        int optInt;
        int libraryApiLevel = AppMetrica.getLibraryApiLevel();
        ap apVar = this.t;
        synchronized (apVar) {
            optInt = apVar.f898a.a().optInt("last_migration_api_level", 0);
        }
        Integer valueOf = Integer.valueOf(optInt);
        if (valueOf.intValue() < libraryApiLevel) {
            this.o.getClass();
            List<AbstractC0338j5> listOf = CollectionsKt.listOf(new C0364k5(this));
            int intValue = valueOf.intValue();
            for (AbstractC0338j5 abstractC0338j5 : listOf) {
                abstractC0338j5.a(intValue);
            }
            this.t.b(libraryApiLevel);
        }
    }

    public final boolean x() {
        Eh eh = (Eh) this.k.a();
        return eh.n && eh.isIdentifiersValid() && this.r.didTimePassSeconds(this.n.k, eh.s, "need to check permissions");
    }

    public final boolean y() {
        E9 e9 = this.n;
        return e9.l < e9.j && ((Eh) this.k.a()).o && ((Eh) this.k.a()).isIdentifiersValid();
    }

    public final void z() {
        C0273gh c0273gh = this.k;
        synchronized (c0273gh) {
            c0273gh.f525a = null;
        }
    }

    @Override
    public final void a(C0236f6 c0236f6) {
        String a2 = AbstractC0556rg.a("Event received on service", Db.a(c0236f6.d), c0236f6.getName(), c0236f6.getValue());
        if (a2 != null) {
            this.m.info(a2, new Object[0]);
        }
        String str = this.b.b;
        if (TextUtils.isEmpty(str) || "-1".equals(str)) {
            return;
        }
        this.f.a(c0236f6, new Mi());
    }

    public CounterConfigurationReporterType b() {
        return CounterConfigurationReporterType.MANUAL;
    }

    @Override
    public synchronized void a(F4 f4) {
        long j;
        this.k.a(f4);
        boolean z = false;
        if (Boolean.TRUE.equals(f4.h)) {
            this.m.setEnabled(true);
        } else {
            if (Boolean.FALSE.equals(f4.h)) {
                this.m.setEnabled(false);
            }
        }
        C2 c2 = this.v;
        Set<String> set = f4.o;
        long currentTimeMillis = c2.d.currentTimeMillis();
        boolean z2 = false;
        for (String str : set) {
            Long l = (Long) c2.e.get(str);
            if (l != null) {
                j = l.longValue();
            } else {
                j = -1;
                z2 = true;
            }
            if (currentTimeMillis - j > c2.b) {
                c2.e.put(str, Long.valueOf(currentTimeMillis));
                z = true;
            }
        }
        if (z) {
            c2.a(c2.e);
            c2.f489a.a(c2.e);
        }
        if (z2) {
            this.k.e();
        }
    }

    public C0442n5(Context context, C0261g5 c0261g5, C0411m0 c0411m0, TimePassedChecker timePassedChecker, C0571s5 c0571s5, F4 f4) {
        this.f1113a = context.getApplicationContext();
        this.b = c0261g5;
        this.i = c0411m0;
        this.r = timePassedChecker;
        ap f = c0571s5.f();
        this.t = f;
        this.s = Na.k().t();
        C0685wf a2 = c0571s5.e().a();
        this.c = a2;
        this.v = c0571s5.a(a2);
        C0273gh a3 = c0571s5.a(this);
        this.k = a3;
        PublicLogger a4 = c0571s5.d().a();
        this.m = a4;
        this.d = Na.k().y();
        C0385l0 a5 = c0411m0.a(c0261g5, a4, a2);
        this.h = a5;
        this.l = c0571s5.a();
        C0160c7 b = c0571s5.b(this);
        this.e = b;
        Pi d = c0571s5.d(this);
        this.o = C0571s5.b();
        w();
        C0665vl a6 = C0571s5.a(this, f, new C0416m5(this));
        this.j = a6;
        a4.info("Read app environment for component %s. Value: %s", c0261g5.toString(), a5.a().f1063a);
        C0432ml c = c0571s5.c();
        this.u = c;
        this.n = c0571s5.a(a2, f, a6, b, a5, c, d);
        C0549r9 c2 = C0571s5.c(this);
        this.g = c2;
        this.f = C0571s5.a(this, c2);
        this.q = c0571s5.b(a2);
        this.p = c0571s5.a(d, b, a3, f4, c0261g5, a2);
    }

    @Override
    public final C0261g5 a() {
        return this.b;
    }

    @Override
    public final synchronized void a(Hm hm) {
        this.k.a(hm);
        ((A5) this.p).e();
    }

    public final void a(String str) {
        this.c.j(str).f1283a.flushAsync();
    }
}
