package com.google.android.play.core.appupdate.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicInteger;
final class zzq extends zzn {
    final TaskCompletionSource zza;
    final zzn zzb;
    final zzx zzc;

    zzq(zzx zzxVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zzn zznVar) {
        super(taskCompletionSource);
        this.zzc = zzxVar;
        this.zza = taskCompletionSource2;
        this.zzb = zznVar;
    }

    @Override
    public final void zza() {
        Object obj;
        AtomicInteger atomicInteger;
        zzm zzmVar;
        obj = this.zzc.zzg;
        synchronized (obj) {
            zzx.zzn(this.zzc, this.zza);
            atomicInteger = this.zzc.zzl;
            if (atomicInteger.getAndIncrement() > 0) {
                zzmVar = this.zzc.zzc;
                zzmVar.zzd("Already connected to the service.", new Object[0]);
            }
            zzx.zzp(this.zzc, this.zzb);
        }
    }
}
