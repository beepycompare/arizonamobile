package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class C0199dk implements InterfaceC0474ob {
    public final String f954a;
    public final String b;
    public final PluginErrorDetails c;

    public C0199dk(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f954a = str;
        this.b = str2;
        this.c = pluginErrorDetails;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.getPluginExtension().reportError(this.f954a, this.b, this.c);
    }
}
