package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
public final class C0696x0 implements InterfaceC0190db {
    public final Handler f1276a;
    public final IHandlerExecutor b;
    public final C0648v4 c;

    public C0696x0() {
        IHandlerExecutor a2 = C0570s4.l().g().a();
        this.b = a2;
        this.f1276a = a2.getHandler();
        this.c = new C0648v4();
    }

    @Override
    public final void a(AppMetricaConfig appMetricaConfig, InterfaceC0551rb interfaceC0551rb) {
    }

    @Override
    public final Handler b() {
        return this.f1276a;
    }

    @Override
    public final C0232f2 c() {
        return new C0232f2();
    }

    @Override
    public final Mb d() {
        return new Mb();
    }

    @Override
    public final ICommonExecutor getDefaultExecutor() {
        return this.b;
    }

    @Override
    public final C0648v4 a() {
        return this.c;
    }
}
