package io.appmetrica.analytics.impl;
public final class Y0 implements Runnable {
    public final C0645v1 f851a;

    public Y0(C0645v1 c0645v1) {
        this.f851a = c0645v1;
    }

    @Override
    public final void run() {
        C0645v1.a(this.f851a).sendEventsBuffer();
    }
}
