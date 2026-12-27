package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;
public final class Z0 implements Runnable {
    public final AdRevenue f871a;
    public final C0645v1 b;

    public Z0(C0645v1 c0645v1, AdRevenue adRevenue) {
        this.b = c0645v1;
        this.f871a = adRevenue;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).reportAdRevenue(this.f871a);
    }
}
