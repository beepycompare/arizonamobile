package io.appmetrica.analytics.impl;
public final class RunnableC0662vi implements Runnable {
    public final Ai f1254a;

    public RunnableC0662vi(Ai ai) {
        this.f1254a = ai;
    }

    @Override
    public final void run() {
        Ai ai = this.f1254a;
        Ai.a(ai.f465a, ai.d, ai.e).sendEventsBuffer();
    }
}
