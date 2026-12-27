package io.appmetrica.analytics.impl;

import java.util.Map;
public final class C0256g0 implements InterfaceC0254fo {
    public final C0282h0 f992a;

    public C0256g0(C0282h0 c0282h0) {
        this.f992a = c0282h0;
    }

    @Override
    public final Thread a() {
        return this.f992a.b;
    }

    @Override
    public final StackTraceElement[] b() {
        C0282h0 c0282h0 = this.f992a;
        return (StackTraceElement[]) c0282h0.f1008a.get(c0282h0.b);
    }

    @Override
    public final Map<Thread, StackTraceElement[]> c() {
        return this.f992a.f1008a;
    }
}
