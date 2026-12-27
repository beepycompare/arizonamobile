package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C0721y extends Lambda implements Function1 {
    public final C0565s f1286a;

    public C0721y(C0565s c0565s) {
        super(1);
        this.f1286a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f1286a.e = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
