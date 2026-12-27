package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class E extends Lambda implements Function1 {
    public final C0565s f521a;

    public E(C0565s c0565s) {
        super(1);
        this.f521a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f521a.c = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
