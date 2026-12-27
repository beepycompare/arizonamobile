package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;
import io.appmetrica.analytics.idsync.internal.model.IdSyncConfig;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
public final class C0098f extends SafeRunnable {
    public final h f427a;

    public C0098f(h hVar) {
        this.f427a = hVar;
    }

    @Override
    public final void runSafety() {
        IdSyncConfig idSyncConfig;
        if (this.f427a.f && (idSyncConfig = this.f427a.e) != null) {
            this.f427a.getClass();
            if (h.a(idSyncConfig)) {
                List<RequestConfig> requests = idSyncConfig.getRequests();
                h hVar = this.f427a;
                for (RequestConfig requestConfig : requests) {
                    hVar.d.a(requestConfig);
                }
                h hVar2 = this.f427a;
                IHandlerExecutor iHandlerExecutor = hVar2.c;
                C0098f c0098f = hVar2.g;
                if (c0098f == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("syncRunnable");
                    c0098f = null;
                }
                iHandlerExecutor.executeDelayed(c0098f, this.f427a.b);
            }
        }
    }
}
