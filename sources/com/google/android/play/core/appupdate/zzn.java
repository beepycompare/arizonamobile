package com.google.android.play.core.appupdate;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
final class zzn extends com.google.android.play.core.appupdate.internal.zzn {
    final TaskCompletionSource zza;
    final String zzb;
    final zzr zzc;

    zzn(zzr zzrVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, String str) {
        super(taskCompletionSource);
        this.zzc = zzrVar;
        this.zza = taskCompletionSource2;
        this.zzb = str;
    }

    @Override
    protected final void zza() {
        com.google.android.play.core.appupdate.internal.zzm zzmVar;
        String str;
        Bundle zzi;
        try {
            ?? zze = this.zzc.zza.zze();
            str = this.zzc.zzd;
            zzi = zzr.zzi();
            zze.zzc(str, zzi, new zzp(this.zzc, this.zza));
        } catch (RemoteException e) {
            zzmVar = zzr.zzb;
            zzmVar.zzc(e, "completeUpdate(%s)", this.zzb);
            this.zza.trySetException(new RuntimeException(e));
        }
    }
}
