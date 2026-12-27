package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AnrListener;
public final class RunnableC0386l1 implements Runnable {
    public final AnrListener f1080a;
    public final C0645v1 b;

    public RunnableC0386l1(C0645v1 c0645v1, AnrListener anrListener) {
        this.b = c0645v1;
        this.f1080a = anrListener;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).a(this.f1080a);
    }
}
