package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class Ae implements Vo {
    public final String f462a;

    public Ae(String str) {
        this.f462a = str;
    }

    @Override
    public final To a(String str) {
        if (StringUtils.isNullOrEmpty(str)) {
            return new To(this, false, this.f462a + " is empty.");
        }
        return new To(this, true, "");
    }
}
