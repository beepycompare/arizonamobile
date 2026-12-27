package io.appmetrica.analytics.impl;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
public final class C0287h5 {
    public final CopyOnWriteArrayList f1011a = new CopyOnWriteArrayList();

    public final void a(InterfaceC0674w4 interfaceC0674w4) {
        this.f1011a.add(interfaceC0674w4);
    }

    public final void b(InterfaceC0674w4 interfaceC0674w4) {
        this.f1011a.remove(interfaceC0674w4);
    }

    public final List<InterfaceC0674w4> a() {
        return this.f1011a;
    }
}
