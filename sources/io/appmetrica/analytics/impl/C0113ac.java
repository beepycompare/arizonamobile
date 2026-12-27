package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.ConfigProvider;
import kotlin.Lazy;
import kotlin.LazyKt;
public final class C0113ac implements ConfigProvider {
    public final C0442n5 f892a;
    public final Lazy b = LazyKt.lazy(new Zb(this));

    public C0113ac(C0442n5 c0442n5) {
        this.f892a = c0442n5;
    }

    @Override
    public final Eh getConfig() {
        return (Eh) this.b.getValue();
    }
}
