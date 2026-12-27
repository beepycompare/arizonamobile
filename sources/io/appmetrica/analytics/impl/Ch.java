package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;
public final class Ch extends AbstractC0159c6 {
    public final C0442n5 b;
    public final Bh c;
    public final T3 d;

    public Ch(C0442n5 c0442n5, Bh bh) {
        this(c0442n5, bh, new T3());
    }

    @Override
    public final Eh load(C0133b6 c0133b6) {
        Eh eh = (Eh) super.load(c0133b6);
        eh.m = ((C0765zh) c0133b6.componentArguments).f1324a;
        eh.r = this.b.t.a();
        eh.w = this.b.q.a();
        C0765zh c0765zh = (C0765zh) c0133b6.componentArguments;
        eh.d = c0765zh.b;
        eh.e = c0765zh.c;
        eh.f = c0765zh.d;
        eh.i = c0765zh.e;
        eh.g = c0765zh.f;
        eh.h = c0765zh.g;
        Boolean valueOf = Boolean.valueOf(c0765zh.h);
        Bh bh = this.c;
        eh.j = valueOf;
        eh.k = bh;
        C0765zh c0765zh2 = (C0765zh) c0133b6.componentArguments;
        eh.v = c0765zh2.j;
        Hm hm = c0133b6.f909a;
        C4 c4 = hm.n;
        eh.n = c4.f494a;
        Ye ye = hm.s;
        if (ye != null) {
            eh.s = ye.f863a;
            eh.t = ye.b;
        }
        eh.o = c4.b;
        eh.q = hm.e;
        eh.p = hm.k;
        T3 t3 = this.d;
        Map<String, String> map = c0765zh2.i;
        Q3 f = Na.I.f();
        t3.getClass();
        eh.u = T3.a(map, hm, f);
        eh.x = this.b.v.e.keySet();
        eh.y = this.b.b() == CounterConfigurationReporterType.MAIN;
        return eh;
    }

    @Override
    public final BaseRequestConfig createBlankConfig() {
        return new Eh(this.b);
    }

    public Ch(C0442n5 c0442n5, Bh bh, T3 t3) {
        super(c0442n5.getContext(), c0442n5.a().c());
        this.b = c0442n5;
        this.c = bh;
        this.d = t3;
    }

    public final Eh a() {
        return new Eh(this.b);
    }
}
