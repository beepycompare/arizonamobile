package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzay implements Runnable {
    final zzjg zza;
    final zzaz zzb;

    zzay(zzaz zzazVar, zzjg zzjgVar) {
        this.zza = zzjgVar;
        Objects.requireNonNull(zzazVar);
        this.zzb = zzazVar;
    }

    @Override
    public final void run() {
        zzjg zzjgVar = this.zza;
        zzjgVar.zzaV();
        if (zzae.zza()) {
            zzjgVar.zzaX().zzj(this);
            return;
        }
        zzaz zzazVar = this.zzb;
        boolean zzc = zzazVar.zzc();
        zzazVar.zze(0L);
        if (zzc) {
            zzazVar.zza();
        }
    }
}
