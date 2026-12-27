package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
public final class V3 extends SimpleThreadSafeToggle {
    public final C0763zf f810a;

    public V3(C0763zf c0763zf) {
        super(c0763zf.e(), "[ClientApiTrackingStatusToggle]");
        this.f810a = c0763zf;
    }

    public final void a(boolean z) {
        updateState(z);
        this.f810a.f(z);
    }
}
