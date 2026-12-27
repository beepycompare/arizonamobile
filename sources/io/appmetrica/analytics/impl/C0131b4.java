package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleRegistry;
import io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientActivator;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleClientExecutorProvider;
import io.appmetrica.analytics.modulesapi.internal.client.ProcessDetector;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueContext;
import io.appmetrica.analytics.modulesapi.internal.common.InternalClientModuleFacade;
public final class C0131b4 implements X5 {
    public final Context f904a;
    public final C0107a6 b = new C0107a6(new C0727y5());
    public final C0622u4 c = new C0622u4(C0570s4.l().b(getContext()));
    public final Cb d = new Cb();
    public final C0462o e = C0570s4.l().a();
    public final Z3 f = new Z3();
    public final C0553rd g = new C0553rd();
    public final C0105a4 h = new C0105a4();

    public C0131b4(Context context) {
        this.f904a = context;
    }

    @Override
    public final ActivityLifecycleRegistry getActivityLifecycleRegistry() {
        return this.e;
    }

    @Override
    public final ModuleClientActivator getClientActivator() {
        return this.f;
    }

    @Override
    public final ModuleClientExecutorProvider getClientExecutorProvider() {
        return this.g;
    }

    @Override
    public final ClientStorageProvider getClientStorageProvider() {
        return this.c;
    }

    @Override
    public final Context getContext() {
        return this.f904a;
    }

    @Override
    public final InternalClientModuleFacade getInternalClientModuleFacade() {
        return this.d;
    }

    @Override
    public final Z5 getModuleAdRevenueContext() {
        return this.b;
    }

    @Override
    public final ProcessDetector getProcessDetector() {
        return this.h;
    }

    @Override
    public final ModuleAdRevenueContext getModuleAdRevenueContext() {
        return this.b;
    }
}
