package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.internal.IdentifiersResult;
public final class Po implements InterfaceC0422mb {
    @Override
    public final String a(Context context) {
        IdentifiersResult q = C0570s4.l().b(context).q();
        if (StringUtils.isNullOrEmpty(q.id)) {
            return null;
        }
        return q.id;
    }
}
