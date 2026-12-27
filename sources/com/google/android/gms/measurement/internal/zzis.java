package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzis implements Runnable {
    final zzbh zza;
    final String zzb;
    final zzjd zzc;

    zzis(zzjd zzjdVar, zzbh zzbhVar, String str) {
        this.zza = zzbhVar;
        this.zzb = str;
        Objects.requireNonNull(zzjdVar);
        this.zzc = zzjdVar;
    }

    @Override
    public final void run() {
        zzjd zzjdVar = this.zzc;
        zzjdVar.zzL().zzaa();
        zzjdVar.zzL().zzD(this.zza, this.zzb);
    }
}
