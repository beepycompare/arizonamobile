package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class D extends Lambda implements Function1 {
    public final C0565s f506a;

    public D(C0565s c0565s) {
        super(1);
        this.f506a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f506a.j = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
