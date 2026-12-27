package io.appmetrica.analytics.impl;

import android.location.Location;
import android.os.Bundle;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;
public interface InterfaceC0215eb extends InterfaceC0321id, S6, InterfaceC0551rb {
    InterfaceC0526qb a();

    void a(int i, Bundle bundle);

    @Override
    void a(Location location);

    void a(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig);

    void a(DeferredDeeplinkListener deferredDeeplinkListener);

    void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener);

    void a(ReporterConfig reporterConfig);

    void a(StartupParamsCallback startupParamsCallback, List<String> list);

    @Override
    void a(String str);

    @Override
    void a(String str, String str2);

    @Override
    void a(boolean z);

    @Override
    void a(boolean z, boolean z2);

    void b(AppMetricaConfig appMetricaConfig);

    InterfaceC0500pb c(ReporterConfig reporterConfig);

    @Override
    void clearAppEnvironment();

    C0576sa d();

    String e();

    Map<String, String> g();

    AdvIdentifiersResult h();

    Lc i();

    @Override
    void putAppEnvironmentValue(String str, String str2);

    @Override
    void setDataSendingEnabled(boolean z);

    @Override
    void setUserProfileID(String str);
}
