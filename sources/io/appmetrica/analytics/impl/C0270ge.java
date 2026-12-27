package io.appmetrica.analytics.impl;

import android.os.Process;
public final class C0270ge implements Fl {
    public final int f1004a;

    public C0270ge(int i) {
        this.f1004a = i;
    }

    @Override
    public final boolean a(String str) {
        return this.f1004a != Process.myPid();
    }
}
