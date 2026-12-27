package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
public final class V4 extends Zh {
    public V4(C0169cg c0169cg) {
        super(c0169cg, new CounterConfiguration(), new W8(new Wl(LoggerStorage.getMainPublicOrAnonymousLogger(), "Crash Environment")));
        b().setReporterType(CounterConfigurationReporterType.COMMUTATION);
    }

    @Override
    public final boolean f() {
        return true;
    }
}
