package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
public final class Xh extends C0442n5 {
    public final String w;
    public final W6 x;

    public Xh(Context context, C0261g5 c0261g5, F4 f4, W6 w6, Hm hm, AbstractC0390l5 abstractC0390l5, M9 m9) {
        this(context, c0261g5, new C0411m0(), new TimePassedChecker(), new C0571s5(context, c0261g5, f4, abstractC0390l5, hm, new Sh(w6), Na.k().w().d(), PackageManagerUtils.getAppVersionCodeInt(context), Na.k().l(), m9), w6, f4);
    }

    @Override
    public final synchronized void a(F4 f4) {
        super.a(f4);
        this.x.a(this.w, f4.i);
    }

    public Xh(Context context, C0261g5 c0261g5, C0411m0 c0411m0, TimePassedChecker timePassedChecker, C0571s5 c0571s5, W6 w6, F4 f4) {
        super(context, c0261g5, c0411m0, timePassedChecker, c0571s5, f4);
        this.w = c0261g5.b();
        this.x = w6;
    }
}
