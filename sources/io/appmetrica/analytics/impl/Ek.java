package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreapi.internal.crypto.CryptoProvider;
import io.appmetrica.analytics.coreapi.internal.identifiers.PlatformIdentifiers;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrier;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.FirstExecutionConditionService;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleReporterComponentLifecycle;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.batteryinfo.ChargeTypeProvider;
import io.appmetrica.analytics.coreapi.internal.system.ActiveNetworkTypeProvider;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.modulesapi.internal.common.ExecutorProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModuleSelfReporter;
import io.appmetrica.analytics.modulesapi.internal.service.LocationServiceApi;
import io.appmetrica.analytics.modulesapi.internal.service.ModuleServiceLifecycleController;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceWakeLock;
public final class Ek implements ServiceContext {
    public final ModuleServiceLifecycleController f535a;
    public final C0606te b = new C0606te(getContext());
    public final C0761zd c = new C0761zd();
    public final C0225el d = new C0225el(getContext(), new C0200dl(new Z1()));
    public final C0148bl e = new C0148bl(getContext(), Na.k().y(), Na.k().B().f(getContext()));
    public final S9 f = new S9();
    public final H6 g = new H6();

    public Ek(ModuleServiceLifecycleController moduleServiceLifecycleController) {
        this.f535a = moduleServiceLifecycleController;
    }

    public final C0606te a() {
        return this.b;
    }

    public final C0761zd b() {
        return this.c;
    }

    public final C0148bl c() {
        return this.e;
    }

    public final C0225el d() {
        return this.d;
    }

    @Override
    public final ActivationBarrier getActivationBarrier() {
        return Na.I.B.getActivationBarrier();
    }

    @Override
    public final ActiveNetworkTypeProvider getActiveNetworkTypeProvider() {
        return Na.I.G;
    }

    @Override
    public final ApplicationStateProvider getApplicationStateProvider() {
        return Na.I.l().b;
    }

    @Override
    public final ChargeTypeProvider getChargeTypeProvider() {
        C0207e3 c0207e3;
        Na na = Na.I;
        C0207e3 c0207e32 = na.e;
        if (c0207e32 == null) {
            synchronized (na) {
                c0207e3 = na.e;
                if (c0207e3 == null) {
                    c0207e3 = new C0207e3(na.d.a(), na.l().f1016a);
                    na.e = c0207e3;
                }
            }
            return c0207e3;
        }
        return c0207e32;
    }

    @Override
    public final Context getContext() {
        return Na.I.f685a;
    }

    @Override
    public final CryptoProvider getCryptoProvider() {
        return this.g;
    }

    @Override
    public final DataSendingRestrictionController getDataSendingRestrictionController() {
        return Na.I.h();
    }

    @Override
    public final ExecutorProvider getExecutorProvider() {
        return this.f;
    }

    @Override
    public final FirstExecutionConditionService getFirstExecutionConditionService() {
        return Na.I.B.getFirstExecutionService();
    }

    @Override
    public final LocationServiceApi getLocationServiceApi() {
        return Na.I.m();
    }

    @Override
    public final ModuleServiceLifecycleController getModuleServiceLifecycleController() {
        return this.f535a;
    }

    @Override
    public final ServiceNetworkContext getNetworkContext() {
        return this.b;
    }

    @Override
    public final PermissionExtractor getPermissionExtractor() {
        return Na.I.j();
    }

    @Override
    public final PlatformIdentifiers getPlatformIdentifiers() {
        return Na.I.s();
    }

    @Override
    public final SdkEnvironmentProvider getSdkEnvironmentProvider() {
        return Na.I.v();
    }

    @Override
    public final ModuleSelfReporter getSelfReporter() {
        return this.c;
    }

    @Override
    public final ServiceModuleReporterComponentLifecycle getServiceModuleReporterComponentLifecycle() {
        return Na.I.F;
    }

    @Override
    public final ServiceStorageProvider getServiceStorageProvider() {
        return this.e;
    }

    @Override
    public final ServiceWakeLock getServiceWakeLock() {
        return this.d;
    }
}
