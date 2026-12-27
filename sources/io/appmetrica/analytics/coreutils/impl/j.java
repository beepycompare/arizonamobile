package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class j extends Lambda implements Function0 {
    public final Context f351a;
    public final Intent b;
    public final int c;

    public j(Context context, Intent intent, int i) {
        super(0);
        this.f351a = context;
        this.b = intent;
        this.c = i;
    }

    @Override
    public final Object invoke() {
        return this.f351a.getPackageManager().resolveService(this.b, this.c);
    }
}
