package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class b extends Lambda implements Function0 {
    public final Context f340a;
    public final String b;
    public final int c;

    public b(Context context, String str, int i) {
        super(0);
        this.f340a = context;
        this.b = str;
        this.c = i;
    }

    @Override
    public final Object invoke() {
        return this.f340a.getPackageManager().getApplicationInfo(this.b, this.c);
    }
}
