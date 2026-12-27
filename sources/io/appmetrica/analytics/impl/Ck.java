package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceComponentModuleReporter;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.ServiceModuleCounterReport;
import kotlin.jvm.internal.DefaultConstructorMarker;
public final class Ck implements ServiceComponentModuleReporter {
    public final C0442n5 f505a;
    public final Vk b;

    public Ck(C0442n5 c0442n5, Vk vk) {
        this.f505a = c0442n5;
        this.b = vk;
    }

    @Override
    public final void handleReport(ServiceModuleCounterReport serviceModuleCounterReport) {
        this.b.getClass();
        this.f505a.a(Vk.a(serviceModuleCounterReport));
    }

    public Ck(C0442n5 c0442n5, Vk vk, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c0442n5, (i & 2) != 0 ? new Vk() : vk);
    }
}
