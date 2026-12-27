package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.StartupParamsCallback;
public final class C0511pm implements S6 {
    public final StartupParamsCallback f1158a;
    public final C0537qm b;

    public C0511pm(C0537qm c0537qm, StartupParamsCallback startupParamsCallback) {
        this.b = c0537qm;
        this.f1158a = startupParamsCallback;
    }

    @Override
    public final void a(int i, Bundle bundle) {
        this.b.b(bundle, this.f1158a);
    }
}
