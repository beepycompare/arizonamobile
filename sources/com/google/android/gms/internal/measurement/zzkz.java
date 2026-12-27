package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractFuture;
final class zzkz extends AbstractFuture {
    Object zza;

    zzkz(Object obj, Runnable runnable) {
        this.zza = obj;
    }

    @Override
    protected final void afterDone() {
        this.zza = null;
    }

    @Override
    public final String pendingToString() {
        Object obj = this.zza;
        return obj == null ? "" : obj.toString();
    }

    @Override
    public final boolean set(Object obj) {
        return super.set(obj);
    }

    @Override
    public final boolean setException(Throwable th) {
        return super.setException(th);
    }
}
