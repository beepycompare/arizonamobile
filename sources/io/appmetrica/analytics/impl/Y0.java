package io.appmetrica.analytics.impl;
public final class Y0 implements Runnable {
    public final C0645v1 f854a;

    public Y0(C0645v1 c0645v1) {
        this.f854a = c0645v1;
    }

    @Override
    public final void run() {
        C0645v1.a(this.f854a).sendEventsBuffer();
    }
}
