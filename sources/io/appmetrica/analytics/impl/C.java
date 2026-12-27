package io.appmetrica.analytics.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C extends Lambda implements Function1 {
    public final C0565s f490a;

    public C(C0565s c0565s) {
        super(1);
        this.f490a = c0565s;
    }

    @Override
    public final Object invoke(Object obj) {
        this.f490a.g = (byte[]) obj;
        return Unit.INSTANCE;
    }
}
