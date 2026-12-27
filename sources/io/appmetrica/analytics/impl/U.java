package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class U extends Lambda implements Function0 {
    public final W f790a;

    public U(W w) {
        super(0);
        this.f790a = w;
    }

    @Override
    public final Object invoke() {
        W w = this.f790a;
        K k = w.g;
        Context context = w.f822a;
        k.getClass();
        return K.a(new I(k, context));
    }
}
