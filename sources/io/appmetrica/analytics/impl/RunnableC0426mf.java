package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class RunnableC0426mf implements Runnable {
    public final PluginErrorDetails f1101a;
    public final C0504pf b;

    public RunnableC0426mf(C0504pf c0504pf, PluginErrorDetails pluginErrorDetails) {
        this.b = c0504pf;
        this.f1101a = pluginErrorDetails;
    }

    @Override
    public final void run() {
        ((InterfaceC0500pb) this.b.d.get()).getPluginExtension().reportUnhandledException(this.f1101a);
    }
}
