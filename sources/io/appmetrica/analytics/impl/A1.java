package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;
public final class A1 extends IAppMetricaService.Stub {
    public final C1 f452a;

    public A1(C1 c1) {
        this.f452a = c1;
    }

    @Override
    public final void pauseUserSession(Bundle bundle) {
        this.f452a.pauseUserSession(bundle);
    }

    @Override
    public final void reportData(int i, Bundle bundle) {
        this.f452a.reportData(i, bundle);
    }

    @Override
    public final void resumeUserSession(Bundle bundle) {
        this.f452a.resumeUserSession(bundle);
    }
}
