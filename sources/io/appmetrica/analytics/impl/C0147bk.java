package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class C0147bk implements InterfaceC0474ob {
    public final PluginErrorDetails f917a;

    public C0147bk(PluginErrorDetails pluginErrorDetails) {
        this.f917a = pluginErrorDetails;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.getPluginExtension().reportUnhandledException(this.f917a);
    }
}
