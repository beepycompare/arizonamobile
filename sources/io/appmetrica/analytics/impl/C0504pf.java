package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;
public final class C0504pf implements IPluginReporter {
    public final C0581sf f1154a = new C0581sf();
    public final C0607tf b = new C0607tf();
    public final IHandlerExecutor c = C0570s4.l().g().a();
    public final Provider d;

    public C0504pf(Provider<InterfaceC0500pb> provider) {
        this.d = provider;
    }

    @Override
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        C0581sf c0581sf = this.f1154a;
        c0581sf.f1205a.a(pluginErrorDetails);
        if (c0581sf.c.a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f789a) {
            this.b.getClass();
            this.c.execute(new RunnableC0452nf(this, pluginErrorDetails, str));
        }
    }

    @Override
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        this.f1154a.f1205a.a(pluginErrorDetails);
        this.b.getClass();
        this.c.execute(new RunnableC0426mf(this, pluginErrorDetails));
    }

    @Override
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f1154a.b.a(str);
        this.b.getClass();
        this.c.execute(new RunnableC0478of(this, str, str2, pluginErrorDetails));
    }
}
