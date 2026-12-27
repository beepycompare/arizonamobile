package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
public final class C0622u4 implements ClientStorageProvider {
    public final Zl f1228a;

    public C0622u4(Zl zl) {
        this.f1228a = zl;
    }

    @Override
    public final ModulePreferences modulePreferences(String str) {
        return new C0709xd(str, this.f1228a);
    }
}
