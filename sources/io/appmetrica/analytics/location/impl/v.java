package io.appmetrica.analytics.location.impl;

import android.content.Context;
import android.location.LocationListener;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
public final class v implements LastKnownLocationExtractorProvider {
    public final String f1352a;
    public final s b;
    public final String c;

    public v(String str, s sVar, String str2) {
        this.f1352a = str;
        this.b = sVar;
        this.c = str2;
    }

    @Override
    public final u getExtractor(Context context, PermissionExtractor permissionExtractor, IHandlerExecutor iHandlerExecutor, LocationListener locationListener) {
        return new u(context, this.b.a(permissionExtractor), locationListener, this.f1352a);
    }

    @Override
    public final String getIdentifier() {
        return this.c;
    }
}
