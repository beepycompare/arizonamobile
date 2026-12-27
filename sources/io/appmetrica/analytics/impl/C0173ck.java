package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class C0173ck implements InterfaceC0474ob {
    public final PluginErrorDetails f938a;
    public final String b;

    public C0173ck(PluginErrorDetails pluginErrorDetails, String str) {
        this.f938a = pluginErrorDetails;
        this.b = str;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.getPluginExtension().reportError(this.f938a, this.b);
    }
}
