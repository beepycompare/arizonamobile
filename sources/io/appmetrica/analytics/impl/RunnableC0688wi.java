package io.appmetrica.analytics.impl;
public final class RunnableC0688wi implements Runnable {
    public final String f1272a;
    public final String b;
    public final Ai c;

    public RunnableC0688wi(Ai ai, String str, String str2) {
        this.c = ai;
        this.f1272a = str;
        this.b = str2;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f465a, ai.d, ai.e).putAppEnvironmentValue(this.f1272a, this.b);
    }
}
