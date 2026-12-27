package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
public final class Ld extends SafeRunnable {
    public final Nd f653a;
    public final String b;
    public final byte[] c;

    public Ld(Nd nd, String str, byte[] bArr) {
        this.f653a = nd;
        this.b = str;
        this.c = bArr;
    }

    @Override
    public final void runSafety() {
        Nd.a(this.f653a).setSessionExtra(this.b, this.c);
    }
}
