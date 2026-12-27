package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.collections.CollectionsKt;
public final class N5 implements Z8, InterfaceC0420m9 {
    public final C0160c7 f685a;
    public final AtomicLong b;

    public N5(C0160c7 c0160c7) {
        this.f685a = c0160c7;
        this.b = new AtomicLong(c0160c7.a(Eo.a()));
        c0160c7.a(this);
    }

    @Override
    public final void a() {
        this.b.set(this.f685a.a(Eo.f541a));
    }

    @Override
    public final boolean b() {
        return this.b.get() > 0;
    }

    @Override
    public final void b(List<Integer> list) {
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Number number : list) {
                if (Eo.f541a.contains(Integer.valueOf(number.intValue())) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.b.addAndGet(-i);
    }

    @Override
    public final void a(List<Integer> list) {
        int i = 0;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Number number : list) {
                if (Eo.f541a.contains(Integer.valueOf(number.intValue())) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        this.b.addAndGet(i);
    }
}
