package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class Zf extends Ta {
    public Zf(int i) {
        super(i);
    }

    @Override
    public final int b(C0127b0 c0127b0) {
        if (c0127b0 == null) {
            return 0;
        }
        return StringUtils.getUtf8BytesLength(c0127b0.b) + 12;
    }
}
