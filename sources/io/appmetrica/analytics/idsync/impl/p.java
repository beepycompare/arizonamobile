package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceContext;
public final class p implements s {
    public final ServiceContext f437a;
    public final String b = "id_sync";

    public p(ServiceContext serviceContext) {
        this.f437a = serviceContext;
    }

    @Override
    public final void a(String str, SdkIdentifiers sdkIdentifiers) {
        this.f437a.getSelfReporter().reportEvent(this.b, str);
    }
}
