package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class U extends Lambda implements Function0 {
    public final W f787a;

    public U(W w) {
        super(0);
        this.f787a = w;
    }

    @Override
    public final Object invoke() {
        W w = this.f787a;
        K k = w.g;
        Context context = w.f819a;
        k.getClass();
        return K.a(new I(k, context));
    }
}
