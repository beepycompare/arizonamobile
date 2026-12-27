package io.appmetrica.analytics.impl;
public final class RunnableC0766zi implements Runnable {
    public final String f1325a;
    public final String b;
    public final Ai c;

    public RunnableC0766zi(Ai ai, String str, String str2) {
        this.c = ai;
        this.f1325a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f468a, ai.d, ai.e).reportEvent(this.f1325a, this.b);
    }
}
