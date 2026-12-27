package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
final class zzke implements Runnable {
    final AtomicReference zza;
    final zzlj zzb;

    zzke(zzlj zzljVar, AtomicReference atomicReference) {
        this.zza = atomicReference;
        Objects.requireNonNull(zzljVar);
        this.zzb = zzljVar;
    }

    @Override
    public final void run() {
        AtomicReference atomicReference = this.zza;
        synchronized (atomicReference) {
            zzlj zzljVar = this.zzb;
            atomicReference.set(Boolean.valueOf(zzljVar.zzu.zzc().zzp(zzljVar.zzu.zzv().zzj(), zzfy.zzaa)));
            this.zza.notify();
        }
    }
}
