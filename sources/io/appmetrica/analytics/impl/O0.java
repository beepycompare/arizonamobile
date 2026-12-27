package io.appmetrica.analytics.impl;

import android.content.Intent;
public final class O0 implements Runnable {
    public final Intent f700a;
    public final C0645v1 b;

    public O0(C0645v1 c0645v1, Intent intent) {
        this.b = c0645v1;
        this.f700a = intent;
    }

    @Override
    public final void run() {
        Q7 q7 = this.b.c().b;
        Intent intent = this.f700a;
        q7.getClass();
        if (intent != null) {
            q7.a(intent.getDataString(), false);
        }
    }
}
