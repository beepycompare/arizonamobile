package io.appmetrica.analytics.impl;

import android.os.Process;
public final class Ob implements Fl {
    @Override
    public final boolean a(Lb lb) {
        Integer num = lb.f;
        return num == null || num.intValue() != Process.myPid();
    }
}
