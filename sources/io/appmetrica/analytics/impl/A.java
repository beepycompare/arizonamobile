package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class A extends Lambda implements Function1 {
    public final C0565s f450a;

    public A(C0565s c0565s) {
        super(1);
        this.f450a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f450a.i = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
