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
public final class G0 implements InterfaceC0215eb {
    @Override
    public final void a(int i, Bundle bundle) {
    }

    @Override
    public final void a(Location location) {
    }

    @Override
    public final void a(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
    }

    @Override
    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
    }

    @Override
    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
    }

    @Override
    public final void a(ReporterConfig reporterConfig) {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void a(String str, String str2) {
    }

    @Override
    public final void a(boolean z) {
    }

    @Override
    public final void a(boolean z, boolean z2) {
    }

    @Override
    public final void b(AppMetricaConfig appMetricaConfig) {
    }

    @Override
    public final InterfaceC0500pb c(ReporterConfig reporterConfig) {
        return new Bi();
    }

    @Override
    public final void clearAppEnvironment() {
    }

    @Override
    public final C0576sa d() {
        return new C0576sa();
    }

    @Override
    public final String e() {
        return null;
    }

    @Override
    public final Map<String, String> g() {
        return null;
    }

    @Override
    public final AdvIdentifiersResult h() {
        AdvIdentifiersResult.Details details = AdvIdentifiersResult.Details.INTERNAL_ERROR;
        return new AdvIdentifiersResult(new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"), new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"), new AdvIdentifiersResult.AdvId(null, details, "Device user is in locked state"));
    }

    @Override
    public final Lc i() {
        Yc yc = new Yc();
        return new Lc(yc, new Q7(yc));
    }

    @Override
    public final void putAppEnvironmentValue(String str, String str2) {
    }

    @Override
    public final void setDataSendingEnabled(boolean z) {
    }

    @Override
    public final void setUserProfileID(String str) {
    }

    @Override
    public final void a(StartupParamsCallback startupParamsCallback, List<String> list) {
        startupParamsCallback.onRequestError(StartupParamsCallback.Reason.UNKNOWN, null);
    }

    @Override
    public final InterfaceC0526qb a() {
        return new Ei();
    }
}
