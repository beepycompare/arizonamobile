package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.impl.C0153c0;
import io.appmetrica.analytics.impl.C0179d0;
import io.appmetrica.analytics.impl.C0191dc;
import io.appmetrica.analytics.impl.C0216ec;
import io.appmetrica.analytics.impl.C0570s4;
import io.appmetrica.analytics.impl.H0;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
public class AppMetricaLibraryAdapter {
    private static H0 f213a = new H0();

    public static void activate(Context context) {
        H0 h0 = f213a;
        if (h0.f573a.f947a.a(context).f786a) {
            C0216ec c0216ec = h0.b;
            Context applicationContext = context.getApplicationContext();
            c0216ec.getClass();
            C0570s4.l().g.a(applicationContext);
            C0570s4.l().b().a(applicationContext, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
            return;
        }
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null", new Object[0]);
    }

    public static void reportEvent(String str, String str2, String str3) {
        f213a.a(str, str2, str3);
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        H0 h0 = f213a;
        if (h0.f573a.c.a((Void) null).f786a) {
            h0.b.getClass();
            ModulesFacade.setAdvIdentifiersTracking(z);
        }
    }

    public static void setProxy(H0 h0) {
        f213a = h0;
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        H0 h0 = f213a;
        h0.getClass();
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Subscribe for auto-collected data with api key: " + ApiKeyUtils.createPartialApiKey(str), new Object[0]);
        C0191dc c0191dc = h0.f573a;
        if (c0191dc.g.a(str).f786a && c0191dc.f947a.a(context).f786a) {
            h0.b.getClass();
            C0570s4.l().g.a(context);
            C0179d0 b = C0570s4.l().b();
            b.c.a().executeDelayed(new C0153c0(b, context), b.d);
            ModulesFacade.subscribeForAutoCollectedData(context, str);
        }
    }

    public static void activate(Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        H0 h0 = f213a;
        C0191dc c0191dc = h0.f573a;
        if (c0191dc.f947a.a(context).f786a && c0191dc.b.a(appMetricaLibraryAdapterConfig).f786a) {
            C0216ec c0216ec = h0.b;
            Context applicationContext = context.getApplicationContext();
            c0216ec.getClass();
            C0570s4.l().g.a(applicationContext);
            C0570s4.l().b().a(applicationContext, appMetricaLibraryAdapterConfig);
            return;
        }
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null or invalid config", new Object[0]);
    }
}
