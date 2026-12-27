package io.appmetrica.analytics.impl;
public final class RunnableC0145bi implements Runnable {
    public final String f913a;
    public final Throwable b;
    public final Ai c;

    public RunnableC0145bi(Ai ai, String str, Throwable th) {
        this.c = ai;
        this.f913a = str;
        this.b = th;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f465a, ai.d, ai.e).reportError(this.f913a, this.b);
    }
}
