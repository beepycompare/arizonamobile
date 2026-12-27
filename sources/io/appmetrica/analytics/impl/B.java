package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class B extends Lambda implements Function1 {
    public final C0565s f469a;

    public B(C0565s c0565s) {
        super(1);
        this.f469a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f469a.f = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
