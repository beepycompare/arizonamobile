package io.appmetrica.analytics.impl;

import android.app.Service;
public final class C0670w0 implements B1 {
    public final Service f1259a;

    public C0670w0(Service service) {
        this.f1259a = service;
    }

    public final void a(int i) {
        this.f1259a.stopSelf(i);
    }
}
