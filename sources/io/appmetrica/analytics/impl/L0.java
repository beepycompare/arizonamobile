package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
public final class L0 implements AppMetricaPlugins {
    public final N0 f640a;

    public L0(N0 n0) {
        this.f640a = n0;
    }

    @Override
    public final void reportError(PluginErrorDetails pluginErrorDetails, String str) {
        this.f640a.a(pluginErrorDetails, str);
    }

    @Override
    public final void reportUnhandledException(PluginErrorDetails pluginErrorDetails) {
        this.f640a.a(pluginErrorDetails);
    }

    public L0() {
        this(new N0());
    }

    @Override
    public final void reportError(String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f640a.a(str, str2, pluginErrorDetails);
    }
}
