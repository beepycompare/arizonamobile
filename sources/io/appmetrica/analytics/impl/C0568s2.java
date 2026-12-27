package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AppMetricaConfig;
public final class C0568s2 {
    public static final boolean a(Throwable th) {
        return true;
    }

    public final InterfaceC0293hb a(Context context, AppMetricaConfig appMetricaConfig, InterfaceC0551rb interfaceC0551rb) {
        return new Vh(new Hc(interfaceC0551rb, appMetricaConfig), new InterfaceC0728y6() {
            @Override
            public final boolean a(Throwable th) {
                return C0568s2.a(th);
            }
        }, appMetricaConfig.crashTransformer, new C0292ha(context));
    }
}
