package io.appmetrica.analytics.impl;

import android.util.Base64;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class C0427mg implements Wo, R8 {
    @Override
    public final int a(EnumC0162c9 enumC0162c9) {
        return 2;
    }

    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        if (StringUtils.isNullOrEmpty(c0291h9.b)) {
            return new byte[0];
        }
        return Base64.decode(c0291h9.b, 0);
    }
}
