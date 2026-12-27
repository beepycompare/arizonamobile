package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
public final class C0560rk extends Ah {
    public C0560rk(W6 w6) {
        super(w6);
    }

    @Override
    public final boolean a(Boolean bool) {
        return !this.f464a.isRestrictedForSdk() && ((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue();
    }
}
