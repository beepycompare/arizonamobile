package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.servicecomponents.ActivationBarrierCallback;
import kotlin.jvm.internal.Intrinsics;
public final class C0099g implements ActivationBarrierCallback {
    public final h f428a;

    public C0099g(h hVar) {
        this.f428a = hVar;
    }

    @Override
    public final void onWaitFinished() {
        C0098f c0098f = this.f428a.g;
        if (c0098f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("syncRunnable");
            c0098f = null;
        }
        c0098f.run();
    }
}
