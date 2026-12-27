package com.google.android.gms.measurement.internal;

import java.util.Objects;
final class zzov implements Runnable {
    final zzph zza;
    final zzpg zzb;

    zzov(zzpg zzpgVar, zzph zzphVar) {
        this.zza = zzphVar;
        Objects.requireNonNull(zzpgVar);
        this.zzb = zzpgVar;
    }

    @Override
    public final void run() {
        zzpg zzpgVar = this.zzb;
        zzpgVar.zzav(this.zza);
        zzpgVar.zzc();
    }
}
