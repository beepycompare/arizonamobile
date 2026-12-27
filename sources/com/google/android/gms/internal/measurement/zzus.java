package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import java.util.Objects;
import java.util.concurrent.Executor;
final class zzus implements zzth {
    final zzut zza;

    zzus(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override
    public final ListenableFuture zza(final AsyncFunction asyncFunction, final Executor executor) {
        return zzuy.zza(Futures.transformAsync(Futures.nonCancellationPropagating(this.zza.zzg().zza()), zzxa.zzc(new AsyncFunction() {
            @Override
            public final ListenableFuture apply(Object obj) {
                Void r3 = (Void) obj;
                return zzus.this.zza.zzf().zzb(asyncFunction, executor, null);
            }
        }), MoreExecutors.directExecutor()));
    }
}
