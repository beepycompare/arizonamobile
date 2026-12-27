package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class g extends Lambda implements Function0 {
    public final Context f345a;
    public final String b;

    public g(Context context, String str) {
        super(0);
        this.f345a = context;
        this.b = str;
    }

    @Override
    public final Object invoke() {
        return Boolean.valueOf(this.f345a.getPackageManager().hasSystemFeature(this.b));
    }
}
