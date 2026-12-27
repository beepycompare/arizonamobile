package io.appmetrica.analytics.impl;

import android.content.Context;
import android.net.ConnectivityManager;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.system.NetworkType;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.EnumSet;
public final class F5 implements IExecutionPolicy {
    public final Context f543a;
    public final C0332j b = Na.k().b();
    public final EnumSet c = EnumSet.of(NetworkType.OFFLINE);
    public final String d = "connection based";

    public F5(Context context) {
        this.f543a = context;
    }

    @Override
    public final boolean canBeExecuted() {
        C0332j c0332j = this.b;
        Context context = this.f543a;
        c0332j.getClass();
        C0194df c0194df = AbstractC0297hf.f1019a;
        return !this.c.contains((NetworkType) SystemServiceUtils.accessSystemServiceSafelyOrDefault((ConnectivityManager) context.getSystemService("connectivity"), "getting connection type", "ConnectivityManager", NetworkType.UNDEFINED, new C0271gf()));
    }

    @Override
    public final String description() {
        return this.d;
    }
}
