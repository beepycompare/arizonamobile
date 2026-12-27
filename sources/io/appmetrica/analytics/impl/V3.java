package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
public final class V3 extends SimpleThreadSafeToggle {
    public final C0763zf f807a;

    public V3(C0763zf c0763zf) {
        super(c0763zf.e(), "[ClientApiTrackingStatusToggle]");
        this.f807a = c0763zf;
    }

    public final void a(boolean z) {
        updateState(z);
        this.f807a.f(z);
    }
}
