package io.appmetrica.analytics.impl;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class V extends Lambda implements Function0 {
    public final W f804a;
    public final InterfaceC0146bj b;

    public V(W w, C0435mo c0435mo) {
        super(0);
        this.f804a = w;
        this.b = c0435mo;
    }

    @Override
    public final Object invoke() {
        W w = this.f804a;
        K k = w.h;
        Context context = w.f819a;
        InterfaceC0146bj interfaceC0146bj = this.b;
        k.getClass();
        return K.a(new J(k, context, interfaceC0146bj));
    }
}
