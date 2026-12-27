package io.appmetrica.analytics.coreutils.impl;

import android.content.ComponentName;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class k extends Lambda implements Function0 {
    public final Context f349a;
    public final ComponentName b;
    public final int c;
    public final int d;

    public k(Context context, ComponentName componentName, int i, int i2) {
        super(0);
        this.f349a = context;
        this.b = componentName;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object invoke() {
        this.f349a.getPackageManager().setComponentEnabledSetting(this.b, this.c, this.d);
        return Unit.INSTANCE;
    }
}
