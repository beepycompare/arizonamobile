package io.appmetrica.analytics.impl;

import android.location.Location;
public final class R0 implements Runnable {
    public final Location f745a;
    public final C0645v1 b;

    public R0(C0645v1 c0645v1, Location location) {
        this.b = c0645v1;
        this.f745a = location;
    }

    @Override
    public final void run() {
        B0 b0 = this.b.f1248a;
        Location location = this.f745a;
        b0.getClass();
        A0.c().a(location);
    }
}
