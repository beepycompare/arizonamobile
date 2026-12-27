package io.appmetrica.analytics.impl;
public final class RunnableC0533qi implements Runnable {
    public final String f1170a;
    public final byte[] b;
    public final Ai c;

    public RunnableC0533qi(Ai ai, String str, byte[] bArr) {
        this.c = ai;
        this.f1170a = str;
        this.b = bArr;
    }

    @Override
    public final void run() {
        Ai ai = this.c;
        Ai.a(ai.f465a, ai.d, ai.e).setSessionExtra(this.f1170a, this.b);
    }
}
