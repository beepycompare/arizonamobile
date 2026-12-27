package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
public class C0571s5 {
    public final C0520q5 f1197a;
    public final C0545r5 b;
    protected final Context c;
    public final C0261g5 d;
    public final F4 e;
    public final AbstractC0390l5 f;
    protected final Hm g;
    public final Bh h;
    public final C0136b9 i;
    public final ICommonExecutor j;
    public final C0294hc k;
    public final M9 l;
    public final int m;

    public C0571s5(Context context, C0261g5 c0261g5, F4 f4, AbstractC0390l5 abstractC0390l5, Hm hm, Bh bh, ICommonExecutor iCommonExecutor, int i, C0294hc c0294hc, M9 m9) {
        this(context, c0261g5, f4, abstractC0390l5, hm, bh, iCommonExecutor, new C0136b9(), i, new C0520q5(f4.f542a), new C0545r5(context, c0261g5), c0294hc, m9);
    }

    public static C0549r9 c(C0442n5 c0442n5) {
        return new C0549r9(c0442n5);
    }

    public final C0265g9 a() {
        Context context = this.c;
        C0261g5 c0261g5 = this.d;
        return new C0265g9(new C0394l9(context, c0261g5), this.m);
    }

    public final C0160c7 b(C0442n5 c0442n5) {
        return new C0160c7(c0442n5, Na.I.B().c(this.c, this.d), new Z6(c0442n5.b()), new C0677w7());
    }

    public final C0520q5 d() {
        return this.f1197a;
    }

    public final C0545r5 e() {
        return this.b;
    }

    public final ap f() {
        ap apVar;
        ep c0732ya;
        dp D = Na.I.D();
        C0261g5 c0261g5 = this.d;
        synchronized (D) {
            String valueOf = String.valueOf(c0261g5);
            LinkedHashMap linkedHashMap = D.b;
            Object obj = linkedHashMap.get(valueOf);
            if (obj == null) {
                C0685wf c0685wf = new C0685wf(Na.I.B().b(D.f955a, c0261g5));
                IHandlerExecutor e = Na.I.d.e();
                if (c0261g5.d()) {
                    String str = "appmetrica_vital_" + c0261g5.b + ".dat";
                    c0732ya = new C0675w5(CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(str, new C0732ya(D.f955a, str, e, 0L, 8, null)), TuplesKt.to("appmetrica_vital_main.dat", new C0732ya(D.f955a, "appmetrica_vital_main.dat", e, 0L, 8, null))}));
                } else {
                    c0732ya = new C0732ya(D.f955a, "appmetrica_vital_" + c0261g5.b + ".dat", e, 0L, 8, null);
                }
                obj = new ap(c0685wf, c0732ya, valueOf);
                linkedHashMap.put(valueOf, obj);
            }
            apVar = (ap) obj;
        }
        return apVar;
    }

    public C0571s5(Context context, C0261g5 c0261g5, F4 f4, AbstractC0390l5 abstractC0390l5, Hm hm, Bh bh, ICommonExecutor iCommonExecutor, C0136b9 c0136b9, int i, C0520q5 c0520q5, C0545r5 c0545r5, C0294hc c0294hc, M9 m9) {
        this.c = context;
        this.d = c0261g5;
        this.e = f4;
        this.f = abstractC0390l5;
        this.g = hm;
        this.h = bh;
        this.j = iCommonExecutor;
        this.i = c0136b9;
        this.m = i;
        this.f1197a = c0520q5;
        this.b = c0545r5;
        this.k = c0294hc;
        this.l = m9;
    }

    public final C0432ml c() {
        return new C0432ml(this.c, this.d);
    }

    public final Pi d(C0442n5 c0442n5) {
        Pi pi = new Pi(c0442n5, this.f.a(), this.j);
        C0294hc c0294hc = this.k;
        synchronized (c0294hc) {
            c0294hc.c.add(pi);
        }
        return pi;
    }

    public final C0273gh a(C0442n5 c0442n5) {
        return new C0273gh(new Ch(c0442n5, this.h, new T3()), this.g, new C0765zh(this.e));
    }

    public static C0665vl a(C0442n5 c0442n5, ap apVar, C0416m5 c0416m5) {
        C0639ul c0639ul = new C0639ul(apVar);
        return new C0665vl(c0442n5, c0416m5, new Ea(c0442n5, c0639ul, new C0769zl(c0442n5.h(), "foreground"), AbstractC0749z1.a(), new SystemTimeProvider()), new M2(c0442n5, c0639ul, new C0769zl(c0442n5.h(), M2.g), AbstractC0749z1.a(), new SystemTimeProvider()), new C0613tl(c0442n5, c0639ul));
    }

    public static C0313i5 b() {
        return new C0313i5();
    }

    public final D3 b(C0685wf c0685wf) {
        Context context = this.c;
        return new D3(context, c0685wf, context.getPackageName(), new SafePackageManager());
    }

    public final E9 a(C0685wf c0685wf, ap apVar, C0665vl c0665vl, C0160c7 c0160c7, C0385l0 c0385l0, C0432ml c0432ml, Pi pi) {
        return new E9(c0685wf, apVar, c0665vl, c0160c7, c0385l0, this.i, c0432ml, this.m, new C0494p5(pi), new SystemTimeProvider());
    }

    public static Ni a(C0442n5 c0442n5, C0549r9 c0549r9) {
        return new Ni(c0549r9, c0442n5);
    }

    public K9 a(P9 p9, C0160c7 c0160c7, C0273gh c0273gh, F4 f4, C0261g5 c0261g5, C0685wf c0685wf) {
        return this.l.a(p9, c0160c7, c0273gh, f4, c0261g5, c0685wf).a();
    }

    public final C2 a(C0685wf c0685wf) {
        return new C2(this.d, c0685wf);
    }
}
