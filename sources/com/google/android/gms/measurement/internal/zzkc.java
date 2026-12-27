package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import java.util.Objects;
final class zzkc implements Runnable {
    final String zza;
    final String zzb;
    final long zzc;
    final long zzd;
    final Bundle zze;
    final boolean zzf;
    final boolean zzg;
    final boolean zzh;
    final String zzi;
    final zzlj zzj;

    zzkc(zzlj zzljVar, String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = bundle;
        this.zzf = z;
        this.zzg = z2;
        this.zzh = z3;
        this.zzi = str3;
        Objects.requireNonNull(zzljVar);
        this.zzj = zzljVar;
    }

    @Override
    public final void run() {
        this.zzj.zzG(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }
}
