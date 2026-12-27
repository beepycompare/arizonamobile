package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class L0 implements AppMetricaPlugins {
    public final N0 f643a;

    public L0(N0 n0) {
        this.f643a = n0;
    }

    @Override
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        this.f643a.a(pluginErrorDetails, str);
    }

    @Override
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        this.f643a.a(pluginErrorDetails);
    }

    public L0() {
        this(new N0());
    }

    @Override
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f643a.a(str, str2, pluginErrorDetails);
    }
}
