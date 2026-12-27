package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class RunnableC0452nf implements Runnable {
    public final PluginErrorDetails f1119a;
    public final String b;
    public final C0504pf c;

    public RunnableC0452nf(C0504pf c0504pf, PluginErrorDetails pluginErrorDetails, String str) {
        this.c = c0504pf;
        this.f1119a = pluginErrorDetails;
        this.b = str;
    }

    @Override
    public final void run() {
        ((InterfaceC0500pb) this.c.d.get()).getPluginExtension().reportError(this.f1119a, this.b);
    }
}
