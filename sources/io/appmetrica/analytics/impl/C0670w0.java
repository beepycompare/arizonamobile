package io.appmetrica.analytics.impl;

import android.app.Service;
public final class C0670w0 implements B1 {
    public final Service f1262a;

    public C0670w0(Service service) {
        this.f1262a = service;
    }

    public final void a(int i) {
        this.f1262a.stopSelf(i);
    }
}
