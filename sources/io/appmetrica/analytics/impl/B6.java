package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.Map;
public final class B6 implements InterfaceC0603tb {
    public final C6 f473a;
    public final Zh b;

    public B6(C6 c6) {
        this.f473a = c6;
        this.b = c6.a();
        C0570s4.l().getClass();
    }

    @Override
    public final void a(C0616to c0616to) {
        Qi qi = this.f473a.f493a;
        Ph a2 = qi.a(c0616to, this.b);
        Zh zh = a2.e;
        InterfaceC0562rm interfaceC0562rm = qi.e;
        if (interfaceC0562rm != null) {
            zh.b.setUuid(((C0537qm) interfaceC0562rm).g());
        } else {
            zh.getClass();
        }
        qi.c.b(a2);
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Unhandled exception received: " + c0616to, new Object[0]);
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        Map<String, String> map = appMetricaConfig.errorEnvironment;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                Zh zh = this.b;
                String key = entry.getKey();
                String value = entry.getValue();
                synchronized (zh) {
                    W8 w8 = zh.c;
                    w8.b.b(w8.f826a, key, value);
                }
            }
        }
    }
}
