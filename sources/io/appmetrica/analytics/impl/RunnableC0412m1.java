package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ExternalAttribution;
public final class RunnableC0412m1 implements Runnable {
    public final ExternalAttribution f1092a;
    public final C0645v1 b;

    public RunnableC0412m1(C0645v1 c0645v1, ExternalAttribution externalAttribution) {
        this.b = c0645v1;
        this.f1092a = externalAttribution;
    }

    @Override
    public final void run() {
        C0645v1.a(this.b).a(this.f1092a);
    }
}
