package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
public final class We implements PermissionExtractor {
    @Override
    public final boolean hasPermission(Context context, String str) {
        return false;
    }
}
