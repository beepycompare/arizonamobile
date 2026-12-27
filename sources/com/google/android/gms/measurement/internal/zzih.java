package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzih implements Runnable {
    final zzah zza;
    final zzr zzb;
    final zzjd zzc;

    zzih(zzjd zzjdVar, zzah zzahVar, zzr zzrVar) {
        this.zza = zzahVar;
        this.zzb = zzrVar;
        Objects.requireNonNull(zzjdVar);
        this.zzc = zzjdVar;
    }

    @Override
    public final void run() {
        zzjd zzjdVar = this.zzc;
        zzjdVar.zzL().zzaa();
        zzah zzahVar = this.zza;
        Object zza = zzahVar.zzc.zza();
        zzr zzrVar = this.zzb;
        if (zza == null) {
            zzjdVar.zzL().zzan(zzahVar, zzrVar);
        } else {
            zzjdVar.zzL().zzal(zzahVar, zzrVar);
        }
    }
}
