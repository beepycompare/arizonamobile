package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.permission.PermissionStrategy;
import io.appmetrica.analytics.modulesapi.internal.common.AskForPermissionStrategyModuleProvider;
public final class S7 implements AskForPermissionStrategyModuleProvider {
    public final C0710xe f764a = new C0710xe();

    @Override
    public final PermissionStrategy getAskForPermissionStrategy() {
        return this.f764a;
    }
}
