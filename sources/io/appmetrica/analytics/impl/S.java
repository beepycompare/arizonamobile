package io.appmetrica.analytics.impl;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
public final class S extends Lambda implements Function0 {
    public final W f760a;

    public S(W w) {
        super(0);
        this.f760a = w;
    }

    public static final Void a(W w) {
        w.b();
        return null;
    }

    @Override
    public final FutureTask invoke() {
        final W w = this.f760a;
        return new FutureTask(new Callable() {
            @Override
            public final Object call() {
                return S.a(W.this);
            }
        });
    }
}
