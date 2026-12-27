package io.appmetrica.analytics.impl;

import android.content.Intent;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.BatteryInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeType;
public final class C0182d3 implements Consumer {
    public final C0207e3 f941a;

    public C0182d3(C0207e3 c0207e3) {
        this.f941a = c0207e3;
    }

    @Override
    public final void consume(Object obj) {
        Intent intent = (Intent) obj;
        BatteryInfo batteryInfo = this.f941a.b;
        ChargeType chargeType = batteryInfo == null ? null : batteryInfo.chargeType;
        this.f941a.getClass();
        BatteryInfo a2 = C0207e3.a(intent);
        this.f941a.b = a2;
        if (chargeType != a2.chargeType) {
            this.f941a.f960a.execute(new C0156c3(this, a2));
        }
    }
}
