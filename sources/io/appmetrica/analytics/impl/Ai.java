package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;
public final class Ai implements InterfaceC0500pb {
    public final B0 f468a;
    public final Uh b;
    public final IHandlerExecutor c;
    public final Context d;
    public final ReporterConfig e;
    public final Ki f;
    public final C0504pf g;

    public Ai(ICommonExecutor iCommonExecutor, Context context, String str) {
        this(context.getApplicationContext(), str, new B0());
    }

    public static InterfaceC0500pb a(B0 b0, Context context, ReporterConfig reporterConfig) {
        b0.getClass();
        return A0.a(context).f().c(reporterConfig);
    }

    public final void c(String str) {
        ReporterConfig build = ReporterConfig.newConfigBuilder(str).build();
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0455ni(this, build));
    }

    @Override
    public final void clearAppEnvironment() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0714xi(this));
    }

    @Override
    public final IPluginReporter getPluginExtension() {
        return this.g;
    }

    @Override
    public final void pauseSession() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0248fi(this));
    }

    @Override
    public final void putAppEnvironmentValue(String str, String str2) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0688wi(this, str, str2));
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue) {
        this.b.h.a(adRevenue);
        this.f.getClass();
        this.c.execute(new RunnableC0351ji(this, adRevenue));
    }

    @Override
    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        this.b.j.a(map);
        this.f.getClass();
        this.c.execute(new RunnableC0610ti(this, CollectionUtils.getListFromMap(map)));
    }

    @Override
    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        this.b.i.a(eCommerceEvent);
        this.f.getClass();
        this.c.execute(new RunnableC0403li(this, eCommerceEvent));
    }

    @Override
    public final void reportError(String str, Throwable th) {
        this.b.b.a(str);
        this.f.getClass();
        if (th == null) {
            th = new C0103a2();
            th.fillInStackTrace();
        }
        this.c.execute(new RunnableC0145bi(this, str, th));
    }

    @Override
    public final void reportEvent(String str) {
        this.b.f802a.a(str);
        this.f.getClass();
        this.c.execute(new RunnableC0740yi(this, str));
    }

    @Override
    public final void reportRevenue(Revenue revenue) {
        this.b.g.a(revenue);
        this.f.getClass();
        this.c.execute(new RunnableC0325ii(this, revenue));
    }

    @Override
    public final void reportUnhandledException(Throwable th) {
        this.b.e.a(th);
        this.f.getClass();
        this.c.execute(new RunnableC0197di(this, th));
    }

    @Override
    public final void reportUserProfile(UserProfile userProfile) {
        this.b.f.a(userProfile);
        this.f.getClass();
        this.c.execute(new RunnableC0300hi(this, userProfile));
    }

    @Override
    public final void resumeSession() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0222ei(this));
    }

    @Override
    public final void sendEventsBuffer() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0662vi(this));
    }

    @Override
    public final void setDataSendingEnabled(boolean z) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0429mi(this, z));
    }

    @Override
    public final void setSessionExtra(String str, byte[] bArr) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0533qi(this, str, bArr));
    }

    @Override
    public final void setUserProfileID(String str) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0274gi(this, str));
    }

    public Ai(Context context, String str, B0 b0) {
        this(context, new Uh(), b0, new Ki(), ReporterConfig.newConfigBuilder(str).build());
    }

    @Override
    public final void a(C0616to c0616to) {
        this.b.d.a(c0616to);
        this.f.getClass();
        this.c.execute(new RunnableC0584si(this, c0616to));
    }

    @Override
    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        this.b.h.a(adRevenue);
        this.f.getClass();
        this.c.execute(new RunnableC0558ri(this, adRevenue, z));
    }

    @Override
    public final void reportEvent(String str, String str2) {
        this.b.f802a.a(str);
        this.f.getClass();
        this.c.execute(new RunnableC0766zi(this, str, str2));
    }

    @Override
    public final void reportError(String str, String str2) {
        reportError(str, str2, null);
    }

    @Override
    public final void reportError(String str, String str2, Throwable th) {
        this.b.c.a(str);
        this.f.getClass();
        this.c.execute(new RunnableC0171ci(this, str, str2, th));
    }

    public Ai(Context context, Uh uh, B0 b0, Ki ki, ReporterConfig reporterConfig) {
        this(context, uh, b0, ki, reporterConfig, new C0504pf(new C0377ki(b0, context, reporterConfig)));
    }

    @Override
    public final void a(X x) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0636ui(this, x));
    }

    public Ai(Context context, Uh uh, B0 b0, Ki ki, ReporterConfig reporterConfig, C0504pf c0504pf) {
        this.c = C0570s4.l().g().a();
        this.d = context;
        this.b = uh;
        this.f468a = b0;
        this.f = ki;
        this.e = reporterConfig;
        this.g = c0504pf;
    }

    @Override
    public final void reportEvent(String str, Map<String, Object> map) {
        this.b.f802a.a(str);
        this.f.getClass();
        this.c.execute(new RunnableC0119ai(this, str, CollectionUtils.getListFromMap(map)));
    }

    public final void a(ReporterConfig reporterConfig) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0481oi(this, reporterConfig));
    }

    @Override
    public final void reportEvent(ModuleEvent moduleEvent) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new RunnableC0507pi(this, moduleEvent));
    }
}
