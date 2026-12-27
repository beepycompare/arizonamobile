package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzii implements Runnable {
    final zzah zza;
    final zzjd zzb;

    zzii(zzjd zzjdVar, zzah zzahVar) {
        this.zza = zzahVar;
        Objects.requireNonNull(zzjdVar);
        this.zzb = zzjdVar;
    }

    @Override
    public final void run() {
        zzjd zzjdVar = this.zzb;
        zzjdVar.zzL().zzaa();
        zzah zzahVar = this.zza;
        if (zzahVar.zzc.zza() == null) {
            zzjdVar.zzL().zzam(zzahVar);
        } else {
            zzjdVar.zzL().zzak(zzahVar);
        }
    }
}
