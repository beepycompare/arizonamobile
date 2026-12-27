package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Objects;
final class zzmw implements Runnable {
    final String zza;
    final String zzb;
    final zzr zzc;
    final com.google.android.gms.internal.measurement.zzcs zzd;
    final zznl zze;

    zzmw(zznl zznlVar, String str, String str2, zzr zzrVar, com.google.android.gms.internal.measurement.zzcs zzcsVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzrVar;
        this.zzd = zzcsVar;
        Objects.requireNonNull(zznlVar);
        this.zze = zznlVar;
    }

    @Override
    public final void run() {
        com.google.android.gms.internal.measurement.zzcs zzcsVar;
        zzpp zzk;
        zznl zznlVar;
        zzgb zzZ;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                zznlVar = this.zze;
                zzZ = zznlVar.zzZ();
            } catch (RemoteException e) {
                this.zze.zzu.zzaW().zzb().zzd("Failed to get conditional properties; remote exception", this.zza, this.zzb, e);
            }
            if (zzZ == null) {
                zzic zzicVar = zznlVar.zzu;
                zzicVar.zzaW().zzb().zzc("Failed to get conditional properties; not connected to service", this.zza, this.zzb);
                zzk = zzicVar.zzk();
                zzcsVar = this.zzd;
                zzk.zzau(zzcsVar, arrayList);
            }
            zzr zzrVar = this.zzc;
            Preconditions.checkNotNull(zzrVar);
            arrayList = zzpp.zzav(zzZ.zzr(this.zza, this.zzb, zzrVar));
            zznlVar.zzV();
            zznl zznlVar2 = this.zze;
            zzcsVar = this.zzd;
            zzk = zznlVar2.zzu.zzk();
            zzk.zzau(zzcsVar, arrayList);
        } catch (Throwable th) {
            zznl zznlVar3 = this.zze;
            zznlVar3.zzu.zzk().zzau(this.zzd, arrayList);
            throw th;
        }
    }
}
