package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C0747z extends Lambda implements Function1 {
    public final C0565s f1307a;

    public C0747z(C0565s c0565s) {
        super(1);
        this.f1307a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f1307a.h = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
