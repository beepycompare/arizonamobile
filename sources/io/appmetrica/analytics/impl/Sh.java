package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public final class Sh extends Ah {
    public Sh(W6 w6) {
        super(w6);
    }

    @Override
    public final boolean a(Boolean bool) {
        return !this.f467a.isRestrictedForSdk() && ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
