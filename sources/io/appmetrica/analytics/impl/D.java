package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class D extends Lambda implements Function1 {
    public final C0565s f509a;

    public D(C0565s c0565s) {
        super(1);
        this.f509a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f509a.j = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
