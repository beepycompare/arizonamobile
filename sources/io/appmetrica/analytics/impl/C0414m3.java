package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.buffering.AccumulatingTaskBuffer;
import io.appmetrica.analytics.coreutils.internal.buffering.BatchProcessor;
import io.appmetrica.analytics.coreutils.internal.buffering.DeferredBatchExecutor;
import java.util.List;
public final class C0414m3 {
    public final X8 f1094a;
    public final DeferredBatchExecutor b;

    public C0414m3(X8 x8, IHandlerExecutor iHandlerExecutor) {
        this.f1094a = x8;
        this.b = new DeferredBatchExecutor(iHandlerExecutor, new AccumulatingTaskBuffer(), new BatchProcessor() {
            @Override
            public final void processBatch(List list) {
                C0414m3.a(C0414m3.this, list);
            }
        }, 1000L, "[BufferedEventsWriter]");
    }

    public static final void a(C0414m3 c0414m3, List list) {
        try {
            c0414m3.f1094a.b(list);
            c0414m3.f1094a.a(list);
        } catch (Exception unused) {
        }
    }
}
