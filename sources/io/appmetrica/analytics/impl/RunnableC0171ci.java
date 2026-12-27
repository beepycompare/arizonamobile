package io.appmetrica.analytics.impl;
public final class RunnableC0171ci implements Runnable {
    public final String f936a;
    public final String b;
    public final Throwable c;
    public final Ai d;

    public RunnableC0171ci(Ai ai, String str, String str2, Throwable th) {
        this.d = ai;
        this.f936a = str;
        this.b = str2;
        this.c = th;
    }

    @Override
    public final void run() {
        Ai ai = this.d;
        Ai.a(ai.f468a, ai.d, ai.e).reportError(this.f936a, this.b, this.c);
    }
}
