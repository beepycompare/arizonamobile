package io.appmetrica.analytics.coreutils.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class e extends Lambda implements Function0 {
    public final Context f343a;
    public final String b;
    public final int c;

    public e(Context context, String str, int i) {
        super(0);
        this.f343a = context;
        this.b = str;
        this.c = i;
    }

    @Override
    public final Object invoke() {
        return this.f343a.getPackageManager().getPackageInfo(this.b, this.c);
    }
}
