package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class f extends Lambda implements Function0 {
    public final Context f344a;
    public final ComponentName b;
    public final int c;

    public f(Context context, ComponentName componentName, int i) {
        super(0);
        this.f344a = context;
        this.b = componentName;
        this.c = i;
    }

    @Override
    public final Object invoke() {
        return this.f344a.getPackageManager().getServiceInfo(this.b, this.c);
    }
}
