package io.appmetrica.analytics.impl;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
public final class A6 implements InterfaceC0293hb {
    public final CopyOnWriteArrayList f459a = new CopyOnWriteArrayList();

    @Override
    public final void a(Throwable th, X x) {
        Iterator it = this.f459a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0293hb) it.next()).a(th, x);
        }
    }

    public final void a(InterfaceC0293hb... interfaceC0293hbArr) {
        CollectionsKt.addAll(this.f459a, interfaceC0293hbArr);
    }

    public final void a(List<? extends InterfaceC0293hb> list) {
        this.f459a.addAll(list);
    }

    public final void a() {
        this.f459a.clear();
    }
}
