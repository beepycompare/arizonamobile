package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleConfig;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentContext;
public final class Xk implements ServiceModuleReporterComponentContext {
    public final Ck f845a;
    public final Bk b;

    public Xk(C0442n5 c0442n5, F4 f4) {
        this.f845a = new Ck(c0442n5, null, 2, null);
        this.b = new Bk(f4);
    }

    public final Bk a() {
        return this.b;
    }

    public final Ck b() {
        return this.f845a;
    }

    @Override
    public final ServiceComponentModuleConfig getConfig() {
        return this.b;
    }

    @Override
    public final ServiceComponentModuleReporter getReporter() {
        return this.f845a;
    }
}
