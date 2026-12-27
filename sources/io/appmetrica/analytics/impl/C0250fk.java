package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;
public final class C0250fk implements InterfaceC0474ob {
    public final ModuleEvent f987a;

    public C0250fk(ModuleEvent moduleEvent) {
        this.f987a = moduleEvent;
    }

    @Override
    public final void a(InterfaceC0500pb interfaceC0500pb) {
        interfaceC0500pb.reportEvent(this.f987a);
    }
}
