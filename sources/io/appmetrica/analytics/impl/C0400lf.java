package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import java.util.concurrent.TimeUnit;
public final class C0400lf implements Vc, ActivationBarrierCallback {
    public final L9 f1087a;
    public final Uc b;
    public final Uc c;

    public C0400lf(L9 l9, C0273gh c0273gh, F4 f4, C0685wf c0685wf) {
        this.f1087a = l9;
        Uc uc = new Uc(c0273gh, f4, c0685wf);
        this.b = uc;
        this.c = uc;
        if (uc.b()) {
            return;
        }
        Na.k().a().subscribe(TimeUnit.SECONDS.toMillis(AbstractC0109a8.f890a.longValue()), Na.k().w().f(), this);
    }

    @Override
    public final Z8 a() {
        return this.c;
    }

    @Override
    public final void onWaitFinished() {
        this.b.a();
        ((A5) this.f1087a.a()).e();
    }
}
