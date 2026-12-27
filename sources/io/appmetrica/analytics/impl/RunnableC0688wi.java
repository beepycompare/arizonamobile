package io.appmetrica.analytics.impl;
public final class RunnableC0688wi implements Runnable {
    public final String f1275a;
    public final String b;
    public final Ai c;

    public RunnableC0688wi(Ai ai, String str, String str2) {
        this.c = ai;
        this.f1275a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f468a, ai.d, ai.e).putAppEnvironmentValue(this.f1275a, this.b);
    }
}
