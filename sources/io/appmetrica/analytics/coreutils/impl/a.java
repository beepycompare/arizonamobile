package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class a extends Lambda implements Function0 {
    public final Context f342a;
    public final ComponentName b;
    public final int c;

    public a(Context context, ComponentName componentName, int i) {
        super(0);
        this.f342a = context;
        this.b = componentName;
        this.c = i;
    }

    @Override
    public final Object invoke() {
        return this.f342a.getPackageManager().getActivityInfo(this.b, this.c);
    }
}
