package io.appmetrica.analytics.impl;
public final class RunnableC0155c2 implements Runnable {
    public final Be f924a;
    public final Q7 b;

    public RunnableC0155c2(C0206e2 c0206e2, Q7 q7) {
        this.f924a = c0206e2;
        this.b = q7;
    }

    @Override
    public final void run() {
        this.f924a.consume(this.b);
    }
}
