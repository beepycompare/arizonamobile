package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.Objects;
final class zzmp implements Runnable {
    final zzbh zza;
    final String zzb;
    final com.google.android.gms.internal.measurement.zzcs zzc;
    final zznl zzd;

    zzmp(zznl zznlVar, zzbh zzbhVar, String str, com.google.android.gms.internal.measurement.zzcs zzcsVar) {
        this.zza = zzbhVar;
        this.zzb = str;
        this.zzc = zzcsVar;
        Objects.requireNonNull(zznlVar);
        this.zzd = zznlVar;
    }

    @Override
    public final void run() {
        com.google.android.gms.internal.measurement.zzcs zzcsVar;
        zzpp zzk;
        zznl zznlVar;
        zzgb zzZ;
        byte[] bArr = null;
        try {
            try {
                zznlVar = this.zzd;
                zzZ = zznlVar.zzZ();
            } catch (RemoteException e) {
                this.zzd.zzu.zzaW().zzb().zzb("Failed to send event to the service to bundle", e);
            }
            if (zzZ == null) {
                zzic zzicVar = zznlVar.zzu;
                zzicVar.zzaW().zzb().zza("Discarding data. Failed to send event to service to bundle");
                zzk = zzicVar.zzk();
                zzcsVar = this.zzc;
                zzk.zzar(zzcsVar, bArr);
            }
            bArr = zzZ.zzk(this.zza, this.zzb);
            zznlVar.zzV();
            zznl zznlVar2 = this.zzd;
            zzcsVar = this.zzc;
            zzk = zznlVar2.zzu.zzk();
            zzk.zzar(zzcsVar, bArr);
        } catch (Throwable th) {
            zznl zznlVar3 = this.zzd;
            zznlVar3.zzu.zzk().zzar(this.zzc, null);
            throw th;
        }
    }
}
