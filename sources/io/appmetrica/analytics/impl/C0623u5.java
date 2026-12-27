package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
public final class C0623u5 extends Lambda implements Function1 {
    public static final C0623u5 f1232a = new C0623u5();

    public C0623u5() {
        super(1);
    }

    @Override
    public final Object invoke(Object obj) {
        return ((IExecutionPolicy) obj).description();
    }
}
