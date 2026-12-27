package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.buffering.BatchProcessor;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
public final class C0440n3 implements BatchProcessor, FunctionAdapter {
    public final C0466o3 f1111a;

    public C0440n3(C0466o3 c0466o3) {
        this.f1111a = c0466o3;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof BatchProcessor) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f1111a, C0466o3.class, "processTasks", "processTasks(Ljava/util/List;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override
    public final void processBatch(List list) {
        C0466o3 c0466o3 = this.f1111a;
        c0466o3.getClass();
        try {
            c0466o3.f1129a.invoke(list);
        } catch (Exception unused) {
        }
    }
}
