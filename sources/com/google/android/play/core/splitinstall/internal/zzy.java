package com.google.android.play.core.splitinstall.internal;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicInteger;
final class zzy extends zzv {
    final TaskCompletionSource zza;
    final zzv zzb;
    final zzaf zzc;

    zzy(zzaf zzafVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, zzv zzvVar) {
        super(taskCompletionSource);
        this.zzc = zzafVar;
        this.zza = taskCompletionSource2;
        this.zzb = zzvVar;
    }

    @Override
    public final void zzc() {
        Object obj;
        AtomicInteger atomicInteger;
        zzu zzuVar;
        obj = this.zzc.zzg;
        synchronized (obj) {
            zzaf.zzn(this.zzc, this.zza);
            atomicInteger = this.zzc.zzl;
            if (atomicInteger.getAndIncrement() > 0) {
                zzuVar = this.zzc.zzc;
                zzuVar.zzd("Already connected to the service.", new Object[0]);
            }
            zzaf.zzp(this.zzc, this.zzb);
        }
    }
}
