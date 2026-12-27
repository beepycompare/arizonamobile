package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.cache.CachedDataProvider;
import io.appmetrica.analytics.coreutils.internal.permission.AlwaysAllowPermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.permission.SinglePermissionStrategy;
import io.appmetrica.analytics.coreutils.internal.services.telephony.CellularNetworkTypeExtractor;
import java.util.concurrent.TimeUnit;
public final class C0424md implements Sn {
    public final Context f1102a;
    public final PermissionResolutionStrategy b;
    public final CellularNetworkTypeExtractor c;
    public final CachedDataProvider.CachedData d;

    public C0424md(Context context) {
        PermissionResolutionStrategy alwaysAllowPermissionStrategy;
        this.f1102a = context;
        if (AndroidUtils.isApiAchieved(29)) {
            alwaysAllowPermissionStrategy = new SinglePermissionStrategy(Na.k().j(), "android.permission.READ_PHONE_STATE");
        } else {
            alwaysAllowPermissionStrategy = new AlwaysAllowPermissionStrategy();
        }
        this.b = alwaysAllowPermissionStrategy;
        this.c = new CellularNetworkTypeExtractor(context);
        long millis = TimeUnit.SECONDS.toMillis(20L);
        this.d = new CachedDataProvider.CachedData(millis, millis * 2, "mobile-connection");
    }

    @Override
    public final synchronized C0398ld a() {
        C0398ld c0398ld;
        String str;
        c0398ld = (C0398ld) this.d.getData();
        if (c0398ld == null || this.d.shouldUpdateData()) {
            if (this.b.hasNecessaryPermissions(this.f1102a)) {
                str = this.c.getNetworkType();
            } else {
                str = "unknown";
            }
            c0398ld = new C0398ld(str);
            this.d.setData(c0398ld);
        }
        return c0398ld;
    }
}
