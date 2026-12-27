package io.appmetrica.analytics.impl;

import android.os.Bundle;
import io.appmetrica.analytics.internal.IAppMetricaService;
public final class Yi extends Rh {
    public final C0169cg e;

    public Yi(C0540r0 c0540r0, El el, C0169cg c0169cg) {
        super(c0540r0, el);
        this.e = c0169cg;
    }

    @Override
    public final void a(IAppMetricaService iAppMetricaService) {
        Bundle bundle = new Bundle();
        C0169cg c0169cg = this.e;
        synchronized (c0169cg) {
            bundle.putParcelable("PROCESS_CFG_OBJ", c0169cg);
        }
        iAppMetricaService.resumeUserSession(bundle);
    }
}
