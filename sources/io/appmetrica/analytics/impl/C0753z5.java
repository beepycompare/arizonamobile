package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Arrays;
public final class C0753z5 implements PermissionStrategy {
    public final PermissionStrategy[] f1311a;

    public C0753z5(PermissionStrategy... permissionStrategyArr) {
        this.f1311a = permissionStrategyArr;
    }

    @Override
    public final boolean forbidUsePermission(String str) {
        for (PermissionStrategy permissionStrategy : this.f1311a) {
            if (permissionStrategy.forbidUsePermission(str)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return "CompositePermissionStrategy(strategies=" + Arrays.toString(this.f1311a) + ')';
    }
}
