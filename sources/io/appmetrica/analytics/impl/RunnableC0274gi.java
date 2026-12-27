package io.appmetrica.analytics.impl;
public final class RunnableC0274gi implements Runnable {
    public final String f1005a;
    public final Ai b;

    public RunnableC0274gi(Ai ai, String str) {
        this.b = ai;
        this.f1005a = str;
    }

    @Override
    public final void run() {
        Ai ai = this.b;
        Ai.a(ai.f468a, ai.d, ai.e).setUserProfileID(this.f1005a);
    }
}
