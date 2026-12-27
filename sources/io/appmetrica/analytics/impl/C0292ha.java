package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
public final class C0292ha {
    public final Context f1018a;
    public final C0719xn b;
    public final C0336j3 c;
    public final SafePackageManager d;

    public C0292ha(Context context, C0719xn c0719xn, C0336j3 c0336j3, SafePackageManager safePackageManager) {
        this.f1018a = context;
        this.b = c0719xn;
        this.c = c0336j3;
        this.d = safePackageManager;
    }

    public C0292ha(Context context) {
        this(context, new C0719xn(context, "io.appmetrica.analytics.build_id"), new C0336j3(context, "io.appmetrica.analytics.is_offline"), new SafePackageManager());
    }
}
