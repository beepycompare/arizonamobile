package io.appmetrica.analytics.impl;
public final class RunnableC0662vi implements Runnable {
    public final Ai f1257a;

    public RunnableC0662vi(Ai ai) {
        this.f1257a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f1257a;
        Ai.a(ai.f468a, ai.d, ai.e).sendEventsBuffer();
    }
}
