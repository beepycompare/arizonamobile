package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
final class zzmd implements Runnable {
    final AtomicReference zza;
    final zzr zzb;
    final boolean zzc;
    final zznl zzd;

    zzmd(zznl zznlVar, AtomicReference atomicReference, zzr zzrVar, boolean z) {
        this.zza = atomicReference;
        this.zzb = zzrVar;
        this.zzc = z;
        Objects.requireNonNull(zznlVar);
        this.zzd = zznlVar;
    }

    @Override
    public final void run() {
        AtomicReference atomicReference;
        zznl zznlVar;
        zzgb zzZ;
        AtomicReference atomicReference2 = this.zza;
        synchronized (atomicReference2) {
            try {
                zznlVar = this.zzd;
                zzZ = zznlVar.zzZ();
            } catch (RemoteException e) {
                this.zzd.zzu.zzaW().zzb().zzb("Failed to get all user properties; remote exception", e);
                atomicReference = this.zza;
            }
            if (zzZ == null) {
                zznlVar.zzu.zzaW().zzb().zza("Failed to get all user properties; not connected to service");
                atomicReference2.notify();
                return;
            }
            zzr zzrVar = this.zzb;
            Preconditions.checkNotNull(zzrVar);
            atomicReference2.set(zzZ.zzj(zzrVar, this.zzc));
            zznlVar.zzV();
            atomicReference = this.zza;
            atomicReference.notify();
        }
    }
}
