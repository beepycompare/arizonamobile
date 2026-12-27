package io.appmetrica.analytics.impl;
public final class RunnableC0171ci implements Runnable {
    public final String f933a;
    public final String b;
    public final Throwable c;
    public final Ai d;

    public RunnableC0171ci(Ai ai, String str, String str2, Throwable th) {
        this.d = ai;
        this.f933a = str;
        this.b = str2;
        this.c = th;
    }

    @Override
    public final void run() {
        Ai ai = this.d;
        Ai.a(ai.f465a, ai.d, ai.e).reportError(this.f933a, this.b, this.c);
    }
}
