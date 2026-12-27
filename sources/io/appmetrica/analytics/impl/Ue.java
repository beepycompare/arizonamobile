package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
public final class Ue implements InterfaceC0420m9, Ve {
    public final C0160c7 f796a;
    public final AtomicLong b;

    public Ue(C0160c7 c0160c7) {
        this.f796a = c0160c7;
        this.b = new AtomicLong(c0160c7.a());
        c0160c7.a(this);
    }

    @Override
    public final void a(List<Integer> list) {
        this.b.addAndGet(list.size());
    }

    @Override
    public final void b(List<Integer> list) {
        this.b.addAndGet(-list.size());
    }

    @Override
    public final void a() {
        this.b.set(this.f796a.a());
    }

    public final long b() {
        return this.b.get();
    }
}
