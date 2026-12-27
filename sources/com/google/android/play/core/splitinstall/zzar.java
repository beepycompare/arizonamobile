package com.google.android.play.core.splitinstall;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzar extends com.google.android.play.core.splitinstall.internal.zzv {
    final TaskCompletionSource zza;
    final zzbc zzb;

    zzar(zzbc zzbcVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2) {
        super(taskCompletionSource);
        this.zzb = zzbcVar;
        this.zza = taskCompletionSource2;
    }

    @Override
    protected final void zzc() {
        com.google.android.play.core.splitinstall.internal.zzu zzuVar;
        String str;
        try {
            ?? zze = this.zzb.zza.zze();
            zzbc zzbcVar = this.zzb;
            str = zzbcVar.zzd;
            zze.zzi(str, new zzaz(zzbcVar, this.zza));
        } catch (RemoteException e) {
            zzuVar = zzbc.zzb;
            zzuVar.zzc(e, "getSessionStates", new Object[0]);
            this.zza.trySetException(new RuntimeException(e));
        }
    }
}
