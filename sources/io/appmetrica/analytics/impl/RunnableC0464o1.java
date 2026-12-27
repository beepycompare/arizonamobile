package io.appmetrica.analytics.impl;

import android.app.Activity;
public final class RunnableC0464o1 implements Runnable {
    public final Activity f1128a;
    public final C0645v1 b;

    public RunnableC0464o1(C0645v1 c0645v1, Activity activity) {
        this.b = c0645v1;
        this.f1128a = activity;
    }

    @Override
    public final void run() {
        C0645v1 c0645v1 = this.b;
        Bl bl = c0645v1.h;
        Activity activity = this.f1128a;
        InterfaceC0370kb interfaceC0370kb = c0645v1.c().f649a;
        if (activity != null) {
            bl.f.a(activity);
        }
        if (bl.e.a(activity, EnumC0488p.PAUSED)) {
            interfaceC0370kb.b(activity);
        }
    }
}
