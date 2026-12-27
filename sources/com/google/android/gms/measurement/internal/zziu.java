package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zziu implements Runnable {
    final zzpl zza;
    final zzr zzb;
    final zzjd zzc;

    zziu(zzjd zzjdVar, zzpl zzplVar, zzr zzrVar) {
        this.zza = zzplVar;
        this.zzb = zzrVar;
        Objects.requireNonNull(zzjdVar);
        this.zzc = zzjdVar;
    }

    @Override
    public final void run() {
        zzjd zzjdVar = this.zzc;
        zzjdVar.zzL().zzaa();
        zzpl zzplVar = this.zza;
        Object zza = zzplVar.zza();
        zzr zzrVar = this.zzb;
        if (zza != null) {
            zzjdVar.zzL().zzad(zzplVar, zzrVar);
            return;
        }
        zzjdVar.zzL().zzae(zzplVar.zzb, zzrVar);
    }
}
