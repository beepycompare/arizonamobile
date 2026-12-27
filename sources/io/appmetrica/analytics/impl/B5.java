package io.appmetrica.analytics.impl;
public final class B5 implements Runnable {
    public final Be f475a;
    public final C5 b;

    public B5(C5 c5, Be be) {
        this.b = c5;
        this.f475a = be;
    }

    @Override
    public final void run() {
        synchronized (this.b) {
            C5 c5 = this.b;
            Object obj = c5.f495a;
            if (obj == null) {
                c5.b.add(this.f475a);
            } else {
                this.f475a.consume(obj);
            }
        }
    }
}
