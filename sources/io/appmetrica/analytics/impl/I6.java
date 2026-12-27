package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
public final class I6 {
    public static InterfaceC0195dg a() {
        if (AndroidUtils.isApiAchieved(28)) {
            return new C0246fg();
        }
        return new C0220eg();
    }
}
