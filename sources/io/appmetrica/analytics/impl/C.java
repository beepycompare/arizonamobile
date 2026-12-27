package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C extends Lambda implements Function1 {
    public final C0565s f487a;

    public C(C0565s c0565s) {
        super(1);
        this.f487a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f487a.g = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
