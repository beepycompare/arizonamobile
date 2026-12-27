package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
public final class C0664vk extends C0442n5 {
    public C0664vk(Context context, Hm hm, C0261g5 c0261g5, F4 f4, Bh bh, AbstractC0390l5 abstractC0390l5, C0235f5 c0235f5) {
        this(context, c0261g5, new C0411m0(), new TimePassedChecker(), new C0571s5(context, c0261g5, f4, abstractC0390l5, hm, bh, Na.k().w().d(), PackageManagerUtils.getAppVersionCodeInt(context), Na.k().l(), c0235f5), f4);
    }

    @Override
    public final CounterConfigurationReporterType b() {
        return CounterConfigurationReporterType.SELF_SDK;
    }

    public C0664vk(Context context, C0261g5 c0261g5, C0411m0 c0411m0, TimePassedChecker timePassedChecker, C0571s5 c0571s5, F4 f4) {
        super(context, c0261g5, c0411m0, timePassedChecker, c0571s5, f4);
    }
}
