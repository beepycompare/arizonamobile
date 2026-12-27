package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
final class zzmo implements Runnable {
    final zzr zza;
    final boolean zzb;
    final zzbf zzc;
    final Bundle zzd;
    final zznl zze;

    zzmo(zznl zznlVar, boolean z, zzr zzrVar, boolean z2, zzbf zzbfVar, Bundle bundle) {
        this.zza = zzrVar;
        this.zzb = z2;
        this.zzc = zzbfVar;
        this.zzd = bundle;
        Objects.requireNonNull(zznlVar);
        this.zze = zznlVar;
    }

    @Override
    public final void run() {
        zznl zznlVar = this.zze;
        zzgb zzZ = zznlVar.zzZ();
        if (zzZ == null) {
            zznlVar.zzu.zzaW().zzb().zza("Failed to send default event parameters to service");
            return;
        }
        boolean zzp = zznlVar.zzu.zzc().zzp(null, zzfy.zzaW);
        zzr zzrVar = this.zza;
        if (zzp) {
            Preconditions.checkNotNull(zzrVar);
            zznlVar.zzm(zzZ, this.zzb ? null : this.zzc, zzrVar);
            return;
        }
        try {
            Preconditions.checkNotNull(zzrVar);
            zzZ.zzu(this.zzd, zzrVar);
            zznlVar.zzV();
        } catch (RemoteException e) {
            this.zze.zzu.zzaW().zzb().zzb("Failed to send default event parameters to service", e);
        }
    }
}
