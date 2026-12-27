package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
public final class Zc extends V2 {
    public Zc(Context context, C0169cg c0169cg, ReporterConfig reporterConfig, Qi qi, C0292ha c0292ha) {
        this(context, qi, new Zh(c0169cg, new CounterConfiguration(reporterConfig), new W8(new Wl(LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey), "Crash Environment")), reporterConfig.userProfileID), c0292ha, C0570s4.l().n(), new C0642uo(), new Ug(), new N6(), new C0230f0(), new C0374kf(c0292ha));
    }

    @Override
    public final String j() {
        return "[ManualReporter]";
    }

    public Zc(Context context, Qi qi, Zh zh, C0292ha c0292ha, J6 j6, C0642uo c0642uo, Ug ug, N6 n6, C0230f0 c0230f0, C0374kf c0374kf) {
        super(context, qi, zh, c0292ha, j6, c0642uo, ug, n6, c0230f0, c0374kf);
        C0570s4.l().getClass();
    }
}
