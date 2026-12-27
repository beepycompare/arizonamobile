package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.common.util.concurrent.AsyncCallable;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
final class zzkv extends BroadcastReceiver {
    final AtomicBoolean zza;
    final Context zzb;
    final SettableFuture zzc;
    final AsyncCallable zzd;
    final Executor zze;

    zzkv(AtomicBoolean atomicBoolean, Context context, SettableFuture settableFuture, AsyncCallable asyncCallable, Executor executor) {
        this.zza = atomicBoolean;
        this.zzb = context;
        this.zzc = settableFuture;
        this.zzd = asyncCallable;
        this.zze = executor;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.compareAndSet(false, true)) {
            zzky.zzh(this.zzb, this);
            this.zzc.setFuture(Futures.submitAsync(this.zzd, this.zze));
        }
    }
}
