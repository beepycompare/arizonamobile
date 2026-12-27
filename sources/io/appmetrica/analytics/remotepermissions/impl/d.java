package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import java.util.Set;
import kotlin.collections.SetsKt;
public final class d implements PermissionStrategy {
    public Set f1431a = SetsKt.emptySet();

    public final synchronized void a(Set<String> set) {
        this.f1431a = set;
    }

    @Override
    public final synchronized boolean forbidUsePermission(String str) {
        return !this.f1431a.contains(str);
    }
}
