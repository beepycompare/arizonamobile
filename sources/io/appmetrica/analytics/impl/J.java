package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
public final class J implements Provider {
    public final Context f605a;
    public final InterfaceC0146bj b;
    public final K c;

    public J(K k, Context context, InterfaceC0146bj interfaceC0146bj) {
        this.c = k;
        this.f605a = context;
        this.b = interfaceC0146bj;
    }

    @Override
    public final Object get() {
        return this.c.f625a.a(this.f605a, this.b);
    }
}
