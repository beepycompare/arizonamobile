package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class RunnableC0478of implements Runnable {
    public final String f1139a;
    public final String b;
    public final PluginErrorDetails c;
    public final C0504pf d;

    public RunnableC0478of(C0504pf c0504pf, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.d = c0504pf;
        this.f1139a = str;
        this.b = str2;
        this.c = pluginErrorDetails;
    }

    @Override
    public final void run() {
        ((InterfaceC0500pb) this.d.d.get()).getPluginExtension().reportError(this.f1139a, this.b, this.c);
    }
}
