package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
public final class Bn implements Wo {
    @Override
    public final byte[] a(C0291h9 c0291h9, Eh eh) {
        if (!TextUtils.isEmpty(c0291h9.b)) {
            return StringUtils.getUTF8Bytes(c0291h9.b);
        }
        return new byte[0];
    }
}
