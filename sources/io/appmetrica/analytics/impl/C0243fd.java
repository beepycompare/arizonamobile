package io.appmetrica.analytics.impl;

import kotlin.jvm.functions.Function0;
public final class C0243fd implements Z8 {
    public final Ve f986a;
    public final Function0 b;

    public C0243fd(Ve ve, Function0<Integer> function0) {
        this.f986a = ve;
        this.b = function0;
    }

    @Override
    public final boolean b() {
        return ((Ue) this.f986a).b.get() >= ((long) ((Number) this.b.invoke()).intValue());
    }
}
