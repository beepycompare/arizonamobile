package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;
public final class Cm extends AbstractC0159c6 {
    public final Q3 b;

    public Cm(Context context, String str) {
        this(context, str, new SafePackageManager(), Na.k().f());
    }

    @Override
    public final Dm load(C0133b6 c0133b6) {
        Dm dm = (Dm) super.load(c0133b6);
        Hm hm = c0133b6.f906a;
        dm.d = hm.f;
        dm.e = hm.g;
        Bm bm = (Bm) c0133b6.componentArguments;
        String str = bm.f486a;
        if (str != null) {
            dm.f = str;
            dm.g = bm.b;
        }
        Map<String, String> map = bm.c;
        dm.h = map;
        dm.i = (I3) this.b.a(new I3(map, EnumC0393l8.d));
        Bm bm2 = (Bm) c0133b6.componentArguments;
        dm.k = bm2.d;
        dm.j = bm2.e;
        Hm hm2 = c0133b6.f906a;
        dm.l = hm2.p;
        dm.m = hm2.r;
        long j = hm2.v;
        if (dm.n == 0) {
            dm.n = j;
        }
        return dm;
    }

    @Override
    public final BaseRequestConfig createBlankConfig() {
        return new Dm();
    }

    public Cm(Context context, String str, SafePackageManager safePackageManager, Q3 q3) {
        super(context, str, safePackageManager);
        this.b = q3;
    }

    public final Dm a() {
        return new Dm();
    }
}
