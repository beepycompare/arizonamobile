package io.appmetrica.analytics.impl;
public final class B5 implements Runnable {
    public final Be f472a;
    public final C5 b;

    public B5(C5 c5, Be be) {
        this.b = c5;
        this.f472a = be;
    }

    @Override
    public final void run() {
        synchronized (this.b) {
            C5 c5 = this.b;
            Object obj = c5.f492a;
            if (obj == null) {
                c5.b.add(this.f472a);
            } else {
                this.f472a.consume(obj);
            }
        }
    }
}
