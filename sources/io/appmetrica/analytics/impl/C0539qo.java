package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;
public final class C0539qo extends Rh {
    public final int e;
    public final Bundle f;

    public C0539qo(C0540r0 c0540r0, El el, int i, Bundle bundle) {
        super(c0540r0, el);
        this.e = i;
        this.f = bundle;
    }

    @Override
    public final void a(IAppMetricaService iAppMetricaService) {
        iAppMetricaService.reportData(this.e, this.f);
    }
}
