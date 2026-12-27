package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
public final class Yg implements InterfaceC0433mm {
    public final C0176cn f865a;

    public Yg(C0176cn c0176cn) {
        this.f865a = c0176cn;
    }

    @Override
    public final void a() {
        NetworkTask c = this.f865a.c();
        if (c != null) {
            Na.I.getClass();
            NetworkServiceLocator.getInstance().getNetworkCore().startTask(c);
        }
    }
}
