package io.appmetrica.analytics.impl;

import android.content.res.Configuration;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.util.List;
import kotlin.collections.CollectionsKt;
public final class C0371kc {
    public static List a(Configuration configuration) {
        if (AndroidUtils.isApiAchieved(24)) {
            return AbstractC0397lc.a(configuration);
        }
        return CollectionsKt.listOf(AbstractC0297hf.a(configuration.locale));
    }
}
