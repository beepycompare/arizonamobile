package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Jd extends SafeRunnable {
    public final Nd f615a;
    public final int b;
    public final String c;

    public Jd(Nd nd, int i, String str) {
        this.f615a = nd;
        this.b = i;
        this.c = str;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f615a).a(new C0111aa(this.b, this.c));
    }
}
