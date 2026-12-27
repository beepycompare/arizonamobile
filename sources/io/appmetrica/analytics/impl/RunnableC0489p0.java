package io.appmetrica.analytics.impl;
public final class RunnableC0489p0 implements Runnable {
    public final C0540r0 f1146a;

    public RunnableC0489p0(C0540r0 c0540r0) {
        this.f1146a = c0540r0;
    }

    @Override
    public final void run() {
        C0540r0 c0540r0 = this.f1146a;
        synchronized (c0540r0) {
            if (c0540r0.f1180a != null && c0540r0.a()) {
                try {
                    c0540r0.d = null;
                    c0540r0.f1180a.unbindService(c0540r0.j);
                } catch (Throwable unused) {
                }
            }
            c0540r0.d = null;
        }
    }
}
