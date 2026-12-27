package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeChangeListener;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import java.util.Iterator;
public final class C0156c3 extends SafeRunnable {
    public final BatteryInfo f922a;
    public final C0182d3 b;

    public C0156c3(C0182d3 c0182d3, BatteryInfo batteryInfo) {
        this.b = c0182d3;
        this.f922a = batteryInfo;
    }

    @Override
    public final void runSafety() {
        C0207e3 c0207e3 = this.b.f941a;
        ChargeType chargeType = this.f922a.chargeType;
        ChargeType chargeType2 = C0207e3.d;
        synchronized (c0207e3) {
            Iterator it = c0207e3.c.iterator();
            while (it.hasNext()) {
                ((ChargeTypeChangeListener) it.next()).onChargeTypeChanged(chargeType);
            }
        }
    }
}
