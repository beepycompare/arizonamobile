package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.internal.IAppMetricaService;
public class C0247fh extends Rh {
    public final Ph e;

    public C0247fh(C0540r0 c0540r0, El el, Ph ph) {
        super(c0540r0, el);
        this.e = ph;
    }

    @Override
    public final void a(Throwable th) {
    }

    @Override
    public final void a(IAppMetricaService iAppMetricaService) {
        Ph ph = this.e;
        iAppMetricaService.reportData(ph.c, ph.f722a.d(ph.e.c()));
    }
}
