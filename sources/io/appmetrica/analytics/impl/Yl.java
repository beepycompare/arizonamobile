package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.coreutils.internal.services.ContextPermissionChecker;
public final class Yl implements PermissionExtractor {
    public static final String b = "[SimplePermissionExtractor]";
    public final PermissionStrategy f868a;

    public Yl(PermissionStrategy permissionStrategy) {
        this.f868a = permissionStrategy;
    }

    public final PermissionStrategy a() {
        return this.f868a;
    }

    @Override
    public final boolean hasPermission(Context context, String str) {
        if (this.f868a.forbidUsePermission(str)) {
            return false;
        }
        return ContextPermissionChecker.hasPermission(context, str);
    }
}
