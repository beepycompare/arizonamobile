package io.appmetrica.analytics.impl;

import android.content.Intent;
public final class Q0 implements Runnable {
    public final Intent f727a;
    public final C0645v1 b;

    public Q0(C0645v1 c0645v1, Intent intent) {
        this.b = c0645v1;
        this.f727a = intent;
    }

    @Override
    public final void run() {
        Q7 q7 = this.b.c().b;
        Intent intent = this.f727a;
        q7.getClass();
        if (intent != null) {
            q7.a(intent.getDataString(), false);
        }
    }
}
