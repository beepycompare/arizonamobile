package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.buffering.AccumulatingTaskBuffer;
import io.appmetrica.analytics.coreutils.internal.buffering.DeferredBatchExecutor;
import kotlin.jvm.functions.Function1;
public final class C0466o3 {
    public final Function1 f1129a;
    public final DeferredBatchExecutor b = new DeferredBatchExecutor(Na.k().w().e(), new AccumulatingTaskBuffer(), new C0440n3(this), 1000, "[BufferedTempCacheWriter]");

    public C0466o3(Tn tn) {
        this.f1129a = tn;
    }
}
