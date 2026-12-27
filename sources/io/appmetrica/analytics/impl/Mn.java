package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
public class Mn implements Nk, P9 {
    public final InterfaceC0267gb f674a;
    public final InterfaceC0433mm b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    public Mn(InterfaceC0267gb interfaceC0267gb, InterfaceC0433mm interfaceC0433mm) {
        this.f674a = interfaceC0267gb;
        this.b = interfaceC0433mm;
        Objects.toString(interfaceC0267gb.a());
    }

    public void a() {
    }

    public final void b() {
        if (this.c.get()) {
            return;
        }
        g();
    }

    public final void c() {
        if (this.c.get()) {
            return;
        }
        f();
        a();
    }

    public final InterfaceC0267gb d() {
        return this.f674a;
    }

    public final boolean e() {
        return this.c.get();
    }

    public void f() {
        this.b.a();
    }

    public void g() {
    }

    @Override
    public final void onCreate() {
        this.c.compareAndSet(true, false);
    }

    @Override
    public final void onDestroy() {
        if (this.c.compareAndSet(false, true)) {
            a();
        }
    }

    public final void a(NetworkTask networkTask) {
        Na.I.getClass();
        NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTask);
    }
}
