package io.appmetrica.analytics.impl;

import android.util.SparseArray;
public final class C0415m4 extends AbstractC0372kd {
    public final C0659vf f1098a;

    public C0415m4(C0659vf c0659vf) {
        this.f1098a = c0659vf;
    }

    @Override
    public final void a(int i) {
        this.f1098a.c(i);
    }

    @Override
    public final int b() {
        return (int) this.f1098a.a(-1L);
    }

    @Override
    public final SparseArray<InterfaceC0346jd> c() {
        return new SparseArray<>();
    }
}
