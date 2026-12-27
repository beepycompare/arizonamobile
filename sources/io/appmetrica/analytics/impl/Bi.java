package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;
public class Bi implements InterfaceC0500pb {
    public final C0530qf f483a = new C0530qf();

    @Override
    public final void a(X x) {
    }

    @Override
    public final void a(C0616to c0616to) {
    }

    @Override
    public final void clearAppEnvironment() {
    }

    @Override
    public final IPluginReporter getPluginExtension() {
        return this.f483a;
    }

    @Override
    public final void pauseSession() {
    }

    @Override
    public final void putAppEnvironmentValue(String str, String str2) {
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue) {
    }

    @Override
    public void reportAdRevenue(AdRevenue adRevenue, boolean z) {
    }

    @Override
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
    }

    @Override
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
    }

    @Override
    public final void reportError(String str, String str2) {
    }

    @Override
    public final void reportError(String str, String str2, Throwable th) {
    }

    @Override
    public final void reportError(String str, Throwable th) {
    }

    @Override
    public void reportEvent(ModuleEvent moduleEvent) {
    }

    @Override
    public final void reportEvent(String str) {
    }

    @Override
    public final void reportEvent(String str, String str2) {
    }

    @Override
    public final void reportEvent(String str, Map<String, Object> map) {
    }

    @Override
    public final void reportRevenue(Revenue revenue) {
    }

    @Override
    public final void reportUnhandledException(Throwable th) {
    }

    @Override
    public final void reportUserProfile(UserProfile userProfile) {
    }

    @Override
    public final void resumeSession() {
    }

    @Override
    public final void sendEventsBuffer() {
    }

    @Override
    public final void setDataSendingEnabled(boolean z) {
    }

    @Override
    public final void setSessionExtra(String str, byte[] bArr) {
    }

    @Override
    public final void setUserProfileID(String str) {
    }
}
