package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzif implements Runnable {
    final zzr zza;
    final zzjd zzb;

    zzif(zzjd zzjdVar, zzr zzrVar) {
        this.zza = zzrVar;
        Objects.requireNonNull(zzjdVar);
        this.zzb = zzjdVar;
    }

    @Override
    public final void run() {
        zzjd zzjdVar = this.zzb;
        zzjdVar.zzL().zzaa();
        zzjdVar.zzL().zzaj(this.zza);
    }
}
