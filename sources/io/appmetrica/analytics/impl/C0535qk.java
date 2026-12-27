package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.ArrayList;
import java.util.Map;
public final class C0535qk implements InterfaceC0500pb, IPluginReporter {
    public final ArrayList f1175a = new ArrayList();
    public volatile Ai b;

    @Override
    public final void a(C0616to c0616to) {
        a(new Zj(c0616to));
    }

    @Override
    public final void clearAppEnvironment() {
        a(new C0405lk());
    }

    @Override
    public final IPluginReporter getPluginExtension() {
        return this;
    }

    @Override
    public final void pauseSession() {
        a(new Tj());
    }

    @Override
    public final void putAppEnvironmentValue(String str, String str2) {
        a(new C0379kk(str, str2));
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue) {
        a(new C0121ak(adRevenue));
    }

    @Override
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        a(new C0327ik(map));
    }

    @Override
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        a(new Xj(eCommerceEvent));
    }

    @Override
    public final void reportError(String str, Throwable th) {
        a(new Pj(str, th));
    }

    @Override
    public final void reportEvent(String str) {
        a(new C0457nk(str));
    }

    @Override
    public final void reportRevenue(Revenue revenue) {
        a(new Wj(revenue));
    }

    @Override
    public final void reportUnhandledException(Throwable th) {
        a(new Rj(th));
    }

    @Override
    public final void reportUserProfile(UserProfile userProfile) {
        a(new Vj(userProfile));
    }

    @Override
    public final void resumeSession() {
        a(new Sj());
    }

    @Override
    public final void sendEventsBuffer() {
        a(new C0431mk());
    }

    @Override
    public final void setDataSendingEnabled(boolean z) {
        a(new Yj(z));
    }

    @Override
    public final void setSessionExtra(String str, byte[] bArr) {
        a(new C0276gk(str, bArr));
    }

    @Override
    public final void setUserProfileID(String str) {
        a(new Uj(str));
    }

    @Override
    public final void a(X x) {
        a(new C0353jk(x));
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        a(new C0302hk(adRevenue, z));
    }

    @Override
    public final void reportError(String str, String str2) {
        a(new Qj(str, str2, null));
    }

    @Override
    public final void reportEvent(String str, String str2) {
        a(new C0483ok(str, str2));
    }

    @Override
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        a(new C0147bk(pluginErrorDetails));
    }

    public final void a(InterfaceC0612tk interfaceC0612tk) {
        a(new C0224ek(interfaceC0612tk));
    }

    @Override
    public final void reportError(String str, String str2, Throwable th) {
        a(new Qj(str, str2, th));
    }

    @Override
    public final void reportEvent(String str, Map<String, Object> map) {
        a(new C0509pk(str, map));
    }

    public final synchronized void a(InterfaceC0474ob interfaceC0474ob) {
        if (this.b == null) {
            this.f1175a.add(interfaceC0474ob);
        } else {
            interfaceC0474ob.a(this.b);
        }
    }

    @Override
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        a(new C0173ck(pluginErrorDetails, str));
    }

    @Override
    public final void reportEvent(ModuleEvent moduleEvent) {
        a(new C0250fk(moduleEvent));
    }

    @Override
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        a(new C0199dk(str, str2, pluginErrorDetails));
    }
}
