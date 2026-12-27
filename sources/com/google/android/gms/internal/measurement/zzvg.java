package com.google.android.gms.internal.measurement;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.AsyncCallable;
import java.util.concurrent.Executor;
final class zzvg implements Runnable {
    private AsyncCallable zza;
    private Executor zzb;

    zzvg(AsyncCallable asyncCallable, Executor executor) {
        this.zza = (AsyncCallable) Preconditions.checkNotNull(asyncCallable);
        this.zzb = (Executor) Preconditions.checkNotNull(executor);
    }

    @Override
    public final void run() {
        this.zza = null;
        this.zzb = null;
    }

    final AsyncCallable zza() {
        return this.zza;
    }

    final Executor zzb() {
        return this.zzb;
    }
}
